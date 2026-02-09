# ============================================
# TUGAS STRUKTUR DATA ARRAY
# Name          : Ahmad Na'im
# NIM           : 24106050031
# Class         : Struktur Data B
# Study Program : Informatika
# ============================================

# --------------------------------------------
# Title & Identity
# --------------------------------------------
print("============================================")
print("       TUGAS STRUKTUR DATA ARRAY")
print("============================================")
print("Name          : Ahmad Na'im")
print("NIM           : 24106050031")
print("Class         : Struktur Data B")
print("Study Program : Informatika")
print("============================================\n")

# --------------------------------------------
# Initialization
# --------------------------------------------
MAX = 10
nim = [""] * MAX
name = [""] * MAX
count = 0

# --------------------------------------------
# Validation Functions
# --------------------------------------------
def is_valid_nim(n):
    # NIM must contain digits only
    return n.isdigit()

def is_valid_name(nm):
    # Name must contain alphabet and space only
    for c in nm:
        if not (c.isalpha() or c == " "):
            return False
    return True

# --------------------------------------------
# Show Data
# --------------------------------------------
def show_data():
    if count == 0:
        print("Data is empty")
    else:
        print("\nStudent Data:")
        for i in range(count):
            print(f"{i}. NIM: {nim[i]}, Name: {name[i]}")

# --------------------------------------------
# Insert at Beginning
# --------------------------------------------
def insert_beginning(n, nm):
    global count
    if count == MAX:
        print("Array is full!")
        return

    for i in range(count, 0, -1):
        nim[i] = nim[i - 1]
        name[i] = name[i - 1]

    nim[0] = n
    name[0] = nm
    count += 1
    print("Data added successfully")

# --------------------------------------------
# Insert at Given Position
# --------------------------------------------
def insert_at_position(pos, n, nm):
    global count
    if count == MAX:
        print("Array is full!")
        return

    if pos < 0 or pos > count:
        print("Invalid position!")
        return

    for i in range(count, pos, -1):
        nim[i] = nim[i - 1]
        name[i] = name[i - 1]

    nim[pos] = n
    name[pos] = nm
    count += 1
    print("Data added successfully")

# --------------------------------------------
# Insert at End
# --------------------------------------------
def insert_end(n, nm):
    global count
    if count == MAX:
        print("Array is full!")
        return

    nim[count] = n
    name[count] = nm
    count += 1
    print("Data added successfully")

# --------------------------------------------
# Delete from Beginning
# --------------------------------------------
def delete_beginning():
    global count
    if count == 0:
        print("Array is empty!")
        return

    for i in range(count - 1):
        nim[i] = nim[i + 1]
        name[i] = name[i + 1]

    count -= 1
    print("Data deleted successfully")

# --------------------------------------------
# Delete at Given Position
# --------------------------------------------
def delete_at_position(pos):
    global count
    if count == 0:
        print("Array is empty!")
        return

    if pos < 0 or pos >= count:
        print("Invalid position!")
        return

    for i in range(pos, count - 1):
        nim[i] = nim[i + 1]
        name[i] = name[i + 1]

    count -= 1
    print("Data deleted successfully")

# --------------------------------------------
# Delete from End
# --------------------------------------------
def delete_end():
    global count
    if count == 0:
        print("Array is empty!")
        return

    count -= 1
    print("Data deleted successfully")

# --------------------------------------------
# Delete First Occurrence (by NIM)
# --------------------------------------------
def delete_first_occurrence(n):
    global count
    if count == 0:
        print("Array is empty!")
        return

    for i in range(count):
        if nim[i] == n:
            for j in range(i, count - 1):
                nim[j] = nim[j + 1]
                name[j] = name[j + 1]
            count -= 1
            print("Data deleted successfully")
            return

    print("NIM not found")

# --------------------------------------------
# Main Menu
# --------------------------------------------
while True:
    print("""
1. Insert at Beginning
2. Insert at Given Position
3. Insert at End
4. Delete from Beginning
5. Delete at Given Position
6. Delete from End
7. Delete First Occurrence
8. Show Data
9. Exit
""")

    choice = input("Choose menu: ")

    if choice == "1":
        n = input("Enter NIM: ")
        if not is_valid_nim(n):
            print("Invalid NIM! NIM must contain digits only.")
            continue

        nm = input("Enter Name: ")
        if not is_valid_name(nm):
            print("Invalid Name! Name must contain alphabet characters only.")
            continue

        insert_beginning(n, nm)

    elif choice == "2":
        pos = int(input("Enter position: "))

        n = input("Enter NIM: ")
        if not is_valid_nim(n):
            print("Invalid NIM! NIM must contain digits only.")
            continue

        nm = input("Enter Name: ")
        if not is_valid_name(nm):
            print("Invalid Name! Name must contain alphabet characters only.")
            continue

        insert_at_position(pos, n, nm)

    elif choice == "3":
        n = input("Enter NIM: ")
        if not is_valid_nim(n):
            print("Invalid NIM! NIM must contain digits only.")
            continue

        nm = input("Enter Name: ")
        if not is_valid_name(nm):
            print("Invalid Name! Name must contain alphabet characters only.")
            continue

        insert_end(n, nm)

    elif choice == "4":
        delete_beginning()

    elif choice == "5":
        pos = int(input("Enter position: "))
        delete_at_position(pos)

    elif choice == "6":
        delete_end()

    elif choice == "7":
        n = input("Enter NIM to delete: ")
        delete_first_occurrence(n)

    elif choice == "8":
        show_data()

    elif choice == "9":
        print("Program exited")
        break

    else:
        print("Invalid menu choice")

