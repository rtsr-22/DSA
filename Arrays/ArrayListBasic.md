ArrayList is a resizable array implementation of the List interface in Java.

Part of the java.util package.

It allows dynamic memory allocation, unlike regular arrays.

 [Declaration & Initialization]

### ArrayList<Type> list = new ArrayList<>();

# ArrayList<String> names = new ArrayList<>();
# rrayList<Integer> numbers = new ArrayList<>();

# Bsic Operations

 // 🔹 Insertion
        stringList.add("Apple");                 // Add at end
        stringList.add("Banana");
        stringList.add(1, "Mango");             // Add at specific index

        // 🔹 Accessing Elements
        String fruit = stringList.get(0);       // Get element by index
        System.out.println("First fruit: " + fruit);

        // 🔹 Replacing Elements
        stringList.set(1, "Blueberry");         // Replace "Mango" with "Blueberry"

        // 🔹 Deletion
        stringList.remove(2);                   // Remove by index
        stringList.remove("Apple");             // Remove by value
        // stringList.clear();                  // Uncomment to remove all elements

        // 🔹 Size and Check
        System.out.println("Size: " + stringList.size());
        System.out.println("Contains Banana? " + stringList.contains("Banana"));