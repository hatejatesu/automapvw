package com.yourname.mapper;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.ZipFile;

public class McpDatabase {
    public static Map<String, String> classMappings = new HashMap<>();
    public static Map<String, String> fieldMappings = new HashMap<>();
    public static Map<String, String> methodMappings = new HashMap<>();

    public static void loadMappings() throws Exception {
        System.out.println("[AutoMapper] Загружаем MCP маппинги...");
        // Открываем ZIP-архив
        ZipFile zipFile = new ZipFile("lib/mcp-1.8.8-srg.zip");
        // Читаем именно файл joined.srg из архива
        BufferedReader reader = new BufferedReader(new InputStreamReader(zipFile.getInputStream(zipFile.getEntry("joined.srg"))));

        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(" ");
            if (parts[0].equals("CL:")) {
                // Маппинг класса: CL: bhu net/minecraft/world/World
                classMappings.put(parts[1], parts[2]);
            } else if (parts[0].equals("FD:")) {
                // Маппинг поля: FD: bhu/a net/minecraft/world/World/field_72989_F
                fieldMappings.put(parts[1], parts[2]);
            } else if (parts[0].equals("MD:")) {
                // Маппинг метода: MD: bhu/a (Ldt;)Z net/minecraft/world/World/func_175680_a (Lnet/minecraft/util/BlockPos;)Z
                // Объединяем имя и сигнатуру в ключ: "bhu/a (Ldt;)Z"
                String key = parts[1] + " " + parts[2];
                methodMappings.put(key, parts[3] + " " + parts[4]);
            }
        }
        reader.close();
        zipFile.close();
        System.out.println("[AutoMapper] MCP маппинги загружены! Классов: " + classMappings.size());
    }
}