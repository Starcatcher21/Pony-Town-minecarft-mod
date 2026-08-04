package com.github.starcatcher21.ponytown;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.InflaterInputStream;

public class PonyTownDecoder {

    public static class CharacterData {
        public String name;
        public List<Integer> colors = new ArrayList<>();
        public Map<String, Integer> patternsAndFeatures = new LinkedHashMap<>();

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("=== Character Name ===\n").append(name).append("\n\n");

            sb.append("=== Color Map (Packed Integer Values) ===\n");
            colors.forEach((val) -> sb.append(String.format("color -> Dec: %-10d | Hex Format: 0x%06X%n", val, val)));

            sb.append("\n=== Pattern & Feature Structural IDs ===\n");
            patternsAndFeatures.forEach((key, val) -> sb.append(String.format("%-25s -> ID/Value: %d%n", key, val)));

            return sb.toString();
        }
    }

    public static CharacterData data = null;

    public static void decode(String encodedStr) {
        data = decodePonyTownString(encodedStr);
        System.out.println(data);
    }

    public static CharacterData decodePonyTownString(String base64Payload) {
        CharacterData data = new CharacterData();

        // 1. Base64 Decode
        byte[] compressedBytes = Base64.getDecoder().decode(base64Payload);

        // 2. Decompress Payload using Zlib/Inflater
        byte[] bytes = decompressBytes(compressedBytes);

        // Safety check to ensure byte stream isn't empty or truncated
        if (bytes == null || bytes.length < 7) {
            data.name = "Unknown / Corrupted Data";
            return data;
        }

        // 3. Extract Name
        data.name = extractPrintableName(new String(bytes, StandardCharsets.UTF_8));

        // 4. Extract Pattern IDs
        data.patternsAndFeatures.put("Species Type", (int) (bytes[0] & 0xFF));
        data.patternsAndFeatures.put("Body Pattern Index", (int) (bytes[1] & 0xFF));
        data.patternsAndFeatures.put("Mane Pattern Index", (int) (bytes[2] & 0xFF));
        data.patternsAndFeatures.put("Tail Type ID", (int) (bytes[3] & 0xFF));
        data.patternsAndFeatures.put("Hoof/Leg Pattern Variant", (int) (bytes[4] & 0xFF));
        data.patternsAndFeatures.put("Eye Style ID", (int) (bytes[5] & 0xFF));
        data.patternsAndFeatures.put("Accessory Flags", (int) (bytes[6] & 0xFF));

        // 5. Extract Colors as Packed 24-bit RGB Integers (0xRRGGBB)
        for (int i = 0; i < bytes.length - 2; i++) {
            int r = bytes[i] & 0xFF;
            int g = bytes[i + 1] & 0xFF;
            int b = bytes[i + 2] & 0xFF;

            if ((r > 15 || g > 15 || b > 15) && !(r == 0 && g == 0 && b == 0)) {
                if (i % 4 == 0) {
                    // Combine R, G, B channels into a single 24-bit int (0xRRGGBB)
                    int rgbInt = (r << 16) | (g << 8) | b;
                    data.colors.add(rgbInt);
                }
            }
        }

        return data;
    }

    /**
     * Attempts to decompress zlib/deflate bytes.
     * If decompression fails or raw input was already uncompressed, returns original input bytes.
     */
    private static byte[] decompressBytes(byte[] input) {
        try (ByteArrayInputStream bis = new ByteArrayInputStream(input);
             InflaterInputStream iis = new InflaterInputStream(bis);
             ByteArrayOutputStream bos = new ByteArrayOutputStream()) {

            byte[] buffer = new byte[1024];
            int len;
            while ((len = iis.read(buffer)) > 0) {
                bos.write(buffer, 0, len);
            }
            return bos.toByteArray();

        } catch (IOException e) {
            // Fallback: Payload was not compressed with zlib/deflate, return original raw byte array
            return input;
        }
    }

    private static String extractPrintableName(String text) {
        Pattern pattern = Pattern.compile("[\\p{L}\\p{N}\\p{P}\\p{S}\\s]{3,}");
        Matcher matcher = pattern.matcher(text);
        return matcher.find() ? matcher.group().trim() : "Unknown";
    }
}