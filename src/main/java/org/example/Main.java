package org.example;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static final int SIZE = 8;

    public static void main(String[] args) {
        int[][] colors = new int[SIZE][SIZE];
        Random random = new Random();
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                // для случайных значений воспользуемся готовым решением из библиотеки java.util.Random
                colors[i][j] = random.nextInt(256);
            }
        }
        System.out.println("Исходная матрица:");
        printMatrix(colors);
        System.out.println("Выберите угол поворота (90,180,270 градусов):");
        Scanner scanner = new Scanner(System.in);
        int rotateAngle = scanner.nextInt();
        int[][] rotatedColors = rotateMatrix(colors, rotateAngle);
        System.out.println("Перевернутая матрица:");
        printMatrix(rotatedColors);
    }

    public static int[][] rotateMatrix(int[][] colors, int rotateAngle) {
        int[][] rotatedColors = new int[SIZE][SIZE]; //создаем пустую повернутую матрицу
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                switch (rotateAngle) {
                    case 90:
                        rotatedColors[j][SIZE - 1 - i] = colors[i][j];//поворот на 90
                        break;
                    case 180:
                        rotatedColors[i][j] = colors[SIZE - 1 - i][SIZE - 1 - j];//поворот на 180
                        break;
                    case 270:
                        rotatedColors[SIZE - 1 - j][i] = colors[i][j];//поворот на 270
                        break;
                    default:
                        System.out.println("Некорректный угол поворота!");
                        return colors;
                }

            }
        }
        return rotatedColors;
    }

    public static void printMatrix(int[][] colors) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                // %4d означает, что мы под каждый номер резервируем 4 знака
                // (незанятые будут заполнены пробелами)
                // таким образом, у нас получится ровная таблица
                System.out.format("%4d", colors[i][j]);
            }
            System.out.println();// Переход на следующую строку
        }
    }
}