class ArrayList:
    def __init__(self):
        self.data = []

    # Insert
    def insert(self, value):
        self.data.append(value)

    # Delete
    def delete(self, value):
        if value in self.data:
            self.data.remove(value)

    # Update
    def update(self, index, value):
        if 0 <= index < len(self.data):
            self.data[index] = value

    # Traverse
    def traverse(self):
        print(*(self.data))

# Usage
arr = ArrayList()
arr.insert(10)
arr.insert(20)
arr.traverse()
arr.update(0, 15)
arr.delete(20)
arr.traverse()