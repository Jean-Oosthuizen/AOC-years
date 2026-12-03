# open files
f = open("input1.txt", "r")
lines = f.readlines()

# create dictionary
tally = {}

# go through file line-by-line
for line in lines:
    
    line = line.strip()

    if(tally.get(line)):
        # if the line already exists in the dictionary
        tally[line] += 1
    else:
        # if the line does not exist in the dictionary
        tally[line] = 1

keys = list(tally.keys())
for i in range(len(keys) - 1): # loops

    for j in range(len(keys) - 1 - i): # checks

        if(tally[keys[j]] > tally[keys[j+1]]):
            temp = keys[j] # store val in temp
            keys[j] = keys[j+1] # move right to left
            keys[j+1] = temp # move temp to right

for key in keys:
    print(key + ": " + str(tally[key]))
