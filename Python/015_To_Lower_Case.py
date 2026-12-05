import time

start = time.time()

total = 0
for i in range(50000000):
    total += i

end = time.time()

print(total)
print("Time:", end - start)