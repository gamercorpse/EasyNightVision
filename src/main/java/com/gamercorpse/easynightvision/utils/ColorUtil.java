package com.gamercorpse.easynightvision.utils;

import net.md_5.bungee.api.ChatColor;

import java.awt.Color;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class ColorUtil {

    private static final Pattern HEX_PATTERN = Pattern.compile("&#([A-Fa-f0-9]{6})");
    private static final Pattern BRACKET_HEX_PATTERN = Pattern.compile("\\{#([A-Fa-f0-9]{6})}");
    private static final Pattern GRADIENT_PATTERN = Pattern.compile(
            "<gradient:#([A-Fa-f0-9]{6}):#([A-Fa-f0-9]{6})>(.*?)</gradient>",
            Pattern.CASE_INSENSITIVE
    );

    private ColorUtil() {
    }

    public static String color(String message) {
        if (message == null || message.isEmpty()) {
            return "";
        }

        message = applyGradients(message);
        message = applyHex(message);
        return ChatColor.translateAlternateColorCodes('&', message);
    }

    private static String applyHex(String message) {
        Matcher bracketMatcher = BRACKET_HEX_PATTERN.matcher(message);
        StringBuffer bracketBuffer = new StringBuffer();

        while (bracketMatcher.find()) {
            String hex = bracketMatcher.group(1);
            bracketMatcher.appendReplacement(bracketBuffer, ChatColor.of("#" + hex).toString());
        }

        bracketMatcher.appendTail(bracketBuffer);
        message = bracketBuffer.toString();

        Matcher matcher = HEX_PATTERN.matcher(message);
        StringBuffer buffer = new StringBuffer();

        while (matcher.find()) {
            String hex = matcher.group(1);
            matcher.appendReplacement(buffer, ChatColor.of("#" + hex).toString());
        }

        matcher.appendTail(buffer);
        return buffer.toString();
    }

    private static String applyGradients(String message) {
        Matcher matcher = GRADIENT_PATTERN.matcher(message);
        StringBuffer buffer = new StringBuffer();

        while (matcher.find()) {
            String startHex = matcher.group(1);
            String endHex = matcher.group(2);
            String text = matcher.group(3);

            String gradient = createGradient(text, startHex, endHex);
            matcher.appendReplacement(buffer, Matcher.quoteReplacement(gradient));
        }

        matcher.appendTail(buffer);
        return buffer.toString();
    }

    private static String createGradient(String text, String startHex, String endHex) {
        if (text == null || text.isEmpty()) {
            return "";
        }

        Color start = Color.decode("#" + startHex);
        Color end = Color.decode("#" + endHex);

        StringBuilder builder = new StringBuilder();
        int length = text.length();

        for (int i = 0; i < length; i++) {
            double ratio = length == 1 ? 0 : (double) i / (length - 1);

            int red = interpolate(start.getRed(), end.getRed(), ratio);
            int green = interpolate(start.getGreen(), end.getGreen(), ratio);
            int blue = interpolate(start.getBlue(), end.getBlue(), ratio);

            String hex = String.format("#%02x%02x%02x", red, green, blue);
            builder.append(ChatColor.of(hex)).append(text.charAt(i));
        }

        return builder.toString();
    }

    private static int interpolate(int start, int end, double ratio) {
        return (int) Math.round(start + ((end - start) * ratio));
    }
}