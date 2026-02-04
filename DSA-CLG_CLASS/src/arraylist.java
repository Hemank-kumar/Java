
    import java.util.ArrayList;
import java.util.Arrays;

    public class arraylist {
        public static void main(String[] args) {

            // ====== 1. DECLARATION ======
            ArrayList<String> fruits;  // Declaration only
            ArrayList<Integer> numbers = new ArrayList<>();  // Declaration with initialization
            var dynamicList = new ArrayList<Double>();  // Using 'var' (Java 10+)

            // ====== 2. TYPES OF INITIALIZATION ======

            // Method 1: Default initialization (empty list)
            ArrayList<String> list1 = new ArrayList<>();

            // Method 2: With initial capacity
            ArrayList<String> list2 = new ArrayList<>(10);  // Capacity for 10 elements

            // Method 3: From another collection
            ArrayList<String> list3 = new ArrayList<>(Arrays.asList("Apple", "Banana", "Cherry"));

            // Method 4: Direct initialization (Java 9+)
            ArrayList<String> list4 = new ArrayList<>() {{
                add("Red");
                add("Green");
                add("Blue");
            }};

            // Let's work with a main list
            ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Blue", "Green", "Yellow", "Red"));
            System.out.println("Original list: " + colors);

            // ====== 3. ADDING NEW VALUES ======

            // Add at the end
            colors.add("Purple");
            System.out.println("After adding Purple: " + colors);

            // Add at specific position
            colors.add(1, "Orange");  // Adds at index 1
            System.out.println("After adding Orange at index 1: " + colors);

            // Add multiple elements
            colors.addAll(Arrays.asList("Black", "White"));
            System.out.println("After adding Black and White: " + colors);

            // ====== 4. SEARCHING ======

            // Check if element exists
            boolean hasGreen = colors.contains("Green");
            System.out.println("Contains Green? " + hasGreen);

            // Find index of element (first occurrence)
            int index = colors.indexOf("Red");
            System.out.println("First index of Red: " + index);

            // Find last index of element
            int lastIndex = colors.lastIndexOf("Red");
            System.out.println("Last index of Red: " + lastIndex);

            // ====== 5. DELETION ======

            // Remove by index
            String removed = colors.remove(2);  // Removes element at index 2
            System.out.println("Removed element at index 2: " + removed);
            System.out.println("After removal by index: " + colors);

            // Remove by value (first occurrence)
            boolean isRemoved = colors.remove("Red");
            System.out.println("Removed 'Red'? " + isRemoved);
            System.out.println("After removal by value: " + colors);

            // Remove all occurrences of a value (using removeIf)
            colors.removeIf(color -> color.equals("Red"));
            System.out.println("After removing all 'Red': " + colors);

            // Clear all elements
            colors.clear();
            System.out.println("After clear: " + colors);
            System.out.println("Is list empty? " + colors.isEmpty());

            // ====== 6. COMMON OPERATIONS ======

            // Re-initialize for more examples
            colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow", "Purple"));

            // Get element at index
            String color = colors.get(2);
            System.out.println("\nElement at index 2: " + color);

            // Update element at index
            colors.set(1, "Dark Green");
            System.out.println("After updating index 1: " + colors);

            // Get size of list
            System.out.println("Size of list: " + colors.size());

            // Iterate through list
            System.out.print("All elements: ");
            for (String c : colors) {
                System.out.print(c + " ");
            }

            // ====== 7. DIFFERENT DATA TYPES ======

            // Integer ArrayList
            ArrayList<Integer> ages = new ArrayList<>();
            ages.add(25);
            ages.add(30);
            ages.add(35);
            System.out.println("\n\nAges: " + ages);

            // Double ArrayList
            ArrayList<Double> prices = new ArrayList<>();
            prices.add(19.99);
            prices.add(29.50);
            System.out.println("Prices: " + prices);
        }
    }
