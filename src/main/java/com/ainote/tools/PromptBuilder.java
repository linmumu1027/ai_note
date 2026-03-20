package com.ainote.tools;

public class PromptBuilder {

    public static String build(Byte type, String text) {

        return switch (type) {

            case 1 -> "请对以下内容进行简单总结：\n" + text;

            case 2 -> "请对以下内容进行详细深入总结（包含结构化分析）：\n" + text;

            case 3 -> "请提炼以下内容的核心观点：\n" + text;

            case 4 -> "请提取以下内容的关键词（用逗号分隔）：\n" + text;

            default -> text;
        };
    }
}