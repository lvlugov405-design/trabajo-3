# Factores primos

a = int(input('Ingrese el numero: '))
numero = a
divisor = 2

print("Los factores primos de: ",a," son: ")

while numero > 1:
    if numero % divisor == 0:
        print(divisor , end = " ")
        numero = numero // divisor
    else:
        divisor = divisor + 1 




