FILE_NAME = "students.txt"


def add_student():
    with open(FILE_NAME, "a") as file:
        name = input("Enter student name: ")
        age = input("Enter age: ")
        dept = input("Enter department: ")

        file.write(name + "," + age + "," + dept + "\n")
        print("✅ Record added successfully!")


def view_students():
    try:
        with open(FILE_NAME, "r") as file:
            data = file.readlines()

            if not data:
                print("⚠ No records found!")
                return

            print("\n📋 Student Records:")
            for line in data:
                name, age, dept = line.strip().split(",")
                print(f"Name: {name}, Age: {age}, Dept: {dept}")

    except FileNotFoundError:
        print("⚠ File not found!")


def search_student():
    name_search = input("Enter name to search: ")

    try:
        with open(FILE_NAME, "r") as file:
            found = False

            for line in file:
                name, age, dept = line.strip().split(",")

                if name.lower() == name_search.lower():
                    print(f"🔍 Found: {name}, {age}, {dept}")
                    found = True

            if not found:
                print("❌ Student not found!")

    except FileNotFoundError:
        print("⚠ File not found!")


def delete_student():
    name_delete = input("Enter name to delete: ")

    try:
        with open(FILE_NAME, "r") as file:
            lines = file.readlines()

        with open(FILE_NAME, "w") as file:
            found = False

            for line in lines:
                name, age, dept = line.strip().split(",")

                if name.lower() != name_delete.lower():
                    file.write(line)
                else:
                    found = True

            if found:
                print("🗑 Record deleted successfully!")
            else:
                print("❌ Student not found!")

    except FileNotFoundError:
        print("⚠ File not found!")


def main():
    while True:
        print("\n===== Student Record System =====")
        print("1. Add Student")
        print("2. View Students")
        print("3. Search Student")
        print("4. Delete Student")
        print("5. Exit")

        choice = input("Enter your choice: ")

        if choice == "1":
            add_student()
        elif choice == "2":
            view_students()
        elif choice == "3":
            search_student()   # ✅ fixed missing colon + indentation
        elif choice == "4":
            delete_student()
        elif choice == "5":
            print("🚪 Exiting program...")
            break
        else:
            print("⚠ Invalid choice!")


# Run the program
main()