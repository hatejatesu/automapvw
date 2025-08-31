package com.yourname.mapper;

import java.lang.instrument.Instrumentation;

public class Agent {
    // Этот метод вызывается автоматически, когда JVM запускает агент
    public static void premain(String agentArgs, Instrumentation inst) {
        System.out.println("[AutoMapper] Agent успешно загружен!");

        // Наша Instrumentation - это ключ ко всем манипуляциям
        // Мы сохраняем ее в статическое поле, чтобы использовать в других классах
        AgentData.instrumentation = inst;

        // Даем игре полностью запуститься, а потом начинаем анализ
        // Делаем это в отдельном потоке, чтобы не блокировать главный
        Thread analysisThread = new Thread(() -> {
            try {
                // Ждем 10 секунд, пока Minecraft загрузится
                Thread.sleep(10000);
                System.out.println("[AutoMapper] Начинаем анализ...");

                // Здесь будет вся наша логика:
                // 1. Загрузим MCP маппинги
                McpDatabase.loadMappings();
                // 2. Найдем якорь - главный класс Minecraft
                // 3. Построим граф объектов и сгенерируем маппинги
                MappingGenerator.startAnalysis();

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        analysisThread.start();
    }

    // Этот класс просто хранит общие данные
    public static class AgentData {
        public static Instrumentation instrumentation;
    }
}