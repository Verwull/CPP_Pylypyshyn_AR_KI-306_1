##################################################################################
# Main module
##################################################################################

from Dictaphone import Dictaphone

if __name__ == "__main__":
    device = Dictaphone(volume=70, memory=3)

    device.play()
    device.record()
    device.record()
    device.record()
    device.record()   # тут буде помилка памʼяті
    device.stop()

    print("Volume:", device.get_volume())
    print("Memory left:", device.get_memory())
