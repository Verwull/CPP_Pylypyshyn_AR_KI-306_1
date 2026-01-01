##################################################################################
# Базовий клас: AudioPlayer
##################################################################################

class AudioPlayer:
    """
    Базовий клас AudioPlayer для програвання аудіо.

    Атрибути:
        _volume (int): Гучність програвання (0-100).
        _is_playing (bool): Стан програвання (True, якщо програє, False інакше).
    """

    def __init__(self, volume=50):
        """
        Ініціалізація AudioPlayer.

        Args:
            volume (int): Початкова гучність (за замовчуванням 50).
        """
        self._volume = volume
        self._is_playing = False

    def play(self):
        """Запуск програвання аудіо."""
        self._is_playing = True
        print("AudioPlayer: playing")

    def stop(self):
        """Зупинка програвання аудіо."""
        self._is_playing = False
        print("AudioPlayer: stopped")

    def set_volume(self, volume):
        """
        Встановлення гучності.

        Args:
            volume (int): Нова гучність.
        """
        self._volume = volume

    def get_volume(self):
        """
        Отримання поточної гучності.

        Returns:
            int: Поточна гучність.
        """
        return self._volume

