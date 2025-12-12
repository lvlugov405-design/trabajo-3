#Permutacion y Combinacion

a = int(input('Ingrese el primer numero: '))
b = int(input('Ingrese el segundo numero: '))

factoriala = 1
factorialb = 1
factorialab = 1

if a < b:
    cambio = a
    a = b
    b = cambio
    
i = 1 
while i <= a :
    factoriala = factoriala *i
    i = i + 1
    
j = 1 
while j <= b :
    factorialb = factorialb *j
    j = j + 1

ab = a - b

k = 1 
while k <= ab :
    factorialab = factorialab *k
    k = k + 1

permutacion = factoriala // factorialab
combinacion = factoriala // (factorialb * factorialab)

print("La permutación de los dos números es: " , permutacion)
print("La combinación de los dos números es: " , combinacion)
    
    