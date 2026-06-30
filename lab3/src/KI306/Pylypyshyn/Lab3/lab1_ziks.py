def caesar_cipher_ukrainian(text, step):
    # Повний український алфавіт (33 літери)
    alphabet_upper = "АБВГҐДЕЄЖЗИІЇЙКЛМНОПРСТУФХЦЧШЩЬЮЯ"
    alphabet_lower = "абвгґдеєжзиіїйклмнопрстуфхцчшщьюя"
    
    result = ""

    for char in text:
        if char in alphabet_upper:
            # Знаходимо індекс, додаємо крок і використовуємо modulo 33
            index = alphabet_upper.find(char)
            new_index = (index + step) % 33
            result += alphabet_upper[new_index]
        elif char in alphabet_lower:
            index = alphabet_lower.find(char)
            new_index = (index + step) % 33
            result += alphabet_lower[new_index]
        else:
            # Якщо символ не є літерою (пробіл, розділові знаки), залишаємо як є
            result += char
            
    return result

# Вихідні дані
message = "Привіт, світе! Це шифрування українською мовою."
step = 15

# Шифрування
encrypted = caesar_cipher_ukrainian(message, step)

print(f"Оригінал: {message}")
print(f"Зашифровано (крок {step}): {encrypted}")

# Дешифрування (крок назад)
decrypted = caesar_cipher_ukrainian(encrypted, -step)
print(f"Розшифровано: {decrypted}")