##################################################################################
# Похідний клас: Dictaphone
##################################################################################

from AudioPlayer import AudioPlayer

class Dictaphone(AudioPlayer):
    """Derived class Dictaphone"""

    def __init__(self, volume=50, memory=120):
        super().__init__(volume)     # виклик конструктора базового класу
        self.__memory = memory      # приватне поле памʼяті

    def record(self):
        if self.__memory > 0:
            self.__memory -= 1
            print("Dictaphone: recording")
        else:
            print("Dictaphone: memory full")

    def get_memory(self):
        return self.__memory
