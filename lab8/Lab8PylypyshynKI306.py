##################################################################################
# Copyright (c) 2023 Lviv Polytechnic National University. All Rights Reserved.
#
# SPDX-License-Identifier: AFL-3.0
##################################################################################

import os
import struct
import sys
import math

# ------------------------------
#  Запис результату в текстовий файл
# ------------------------------
def writeResTxt(fName, result):
    with open(fName, 'w', encoding="utf-8") as f:
        f.write(str(result))


# ------------------------------
#  Читання результату з текстового файлу
# ------------------------------
def readResTxt(fName):
    try:
        if os.path.exists(fName):
            with open(fName, 'r', encoding="utf-8") as f:
                return f.read()
        else:
            raise FileNotFoundError(f"File {fName} not found.")
    except FileNotFoundError as e:
        print(e)
        return None


# ------------------------------
#  Запис результату у бінарний файл
# ------------------------------
def writeResBin(fName, result):
    with open(fName, 'wb') as f:
        f.write(struct.pack('f', result))


# ------------------------------
#  Читання результату з бінарного файлу
# ------------------------------
def readResBin(fName):
    try:
        if os.path.exists(fName):
            with open(fName, 'rb') as f:
                return struct.unpack('f', f.read())[0]
        else:
            raise FileNotFoundError(f"File {fName} not found.")
    except FileNotFoundError as e:
        print(e)
        return None


# ------------------------------
#  ОБЧИСЛЕННЯ ЗА ВАРІАНТОМ 16
#  y = 7x / tg(2x − 4)
# ------------------------------
def calculate(x):
    try:
        denominator = math.tan(2 * x - 4)

        if abs(denominator) < 1e-9:
            raise ZeroDivisionError("Ділення на нуль: tg(2x-4) = 0.")

        return 7 * x / denominator

    except ValueError:
        raise ValueError("Неправильне значення аргументу!")
    except ZeroDivisionError as e:
        print(e)
        return None


# ------------------------------
#   ГОЛОВНА ЧАСТИНА
# ------------------------------
if __name__ == "__main__":
    try:
        x = float(input("Введіть x: "))
        result = calculate(x)

        if result is not None:
            print(f"Результат: {result}")

            writeResTxt("textRes.txt", result)
            writeResBin("binRes.bin", result)

            print("Текстовий файл:", readResTxt("textRes.txt"))
            print("Бінарний файл:", readResBin("binRes.bin"))
        else:
            print("Помилка обчислення.")

    except ValueError:
        print("Помилка: введено НЕ число!")
        sys.exit(1)
