public class Main {

    public static void main(String[] args) {
        System.out.println("=== PARAMETER PASSING IN JAVA ===\n");

        testPrimitivePassByValue();
        testObjectPassByReference();
        testArrayPassByReference();
        testStringSpecialCase();
        testWrapperClassSpecialCase();
        testMultipleReferences();
    }

    // =================== 1. PRIMITIVE - PASS BY VALUE ===================
    public static void testPrimitivePassByValue() {
        System.out.println("1. PRIMITIVE TYPES - PASS BY VALUE:");

        int originalValue = 10;
        System.out.println("Trước khi gọi hàm: originalValue = " + originalValue);

        // Truyền primitive value - được COPY vào stack của method
        modifyPrimitive(originalValue);

        System.out.println("Sau khi gọi hàm: originalValue = " + originalValue);
        System.out.println("-> Giá trị KHÔNG thay đổi (pass by value)\n");
    }

    public static void modifyPrimitive(int value) {
        // Stack: value = 10 (COPY của originalValue)
        System.out.println("  Trong hàm, value ban đầu: " + value);

        value = 999; // Chỉ thay đổi COPY trong stack của method này

        System.out.println("  Trong hàm, value sau khi đổi: " + value);
        // Khi method kết thúc, value bị xóa khỏi stack
    }

    // =================== 2. OBJECT - PASS BY REFERENCE ===================
    public static void testObjectPassByReference() {
        System.out.println("2. OBJECTS - PASS BY REFERENCE:");

        Person originalPerson = new Person("Alice", 25);
        System.out.println("Trước khi gọi hàm: " + originalPerson);

        // Truyền object reference - địa chỉ của object được COPY
        modifyObject(originalPerson);

        System.out.println("Sau khi gọi hàm: " + originalPerson);
        System.out.println("-> Object BỊ THAY ĐỔI (pass by reference)\n");
    }

    public static void modifyObject(Person person) {
        // Stack: person (reference COPY, nhưng trỏ đến cùng object trong heap)
        System.out.println("  Trong hàm, person ban đầu: " + person);

        // Thay đổi object trong heap thông qua reference
        person.setName("Bob");
        person.setAge(30);

        System.out.println("  Trong hàm, person sau khi đổi: " + person);
        // Object trong heap đã bị thay đổi!
    }

    // =================== 3. REFERENCE REASSIGNMENT ===================
    public static void testObjectReferenceReassignment() {
        System.out.println("3. OBJECT REFERENCE REASSIGNMENT:");

        Person originalPerson = new Person("Charlie", 35);
        System.out.println("Trước khi gọi hàm: " + originalPerson);

        // Gán reference mới KHÔNG ảnh hưởng original reference
        reassignReference(originalPerson);

        System.out.println("Sau khi gọi hàm: " + originalPerson);
        System.out.println("-> Reference gốc KHÔNG thay đổi\n");
    }

    public static void reassignReference(Person person) {
        // Stack: person (reference COPY)
        System.out.println("  Trong hàm, person ban đầu: " + person);

        // Gán reference mới - CHỈ thay đổi COPY trong stack này
        person = new Person("David", 40);

        System.out.println("  Trong hàm, person sau khi gán mới: " + person);
        // Original reference vẫn trỏ đến object cũ!
    }

    // =================== 4. ARRAY - PASS BY REFERENCE ===================
    public static void testArrayPassByReference() {
        System.out.println("4. ARRAYS - PASS BY REFERENCE:");

        int[] originalArray = {1, 2, 3, 4, 5};
        System.out.println("Trước khi gọi hàm: " + java.util.Arrays.toString(originalArray));

        // Array reference được COPY, nhưng trỏ đến cùng array object
        modifyArray(originalArray);

        System.out.println("Sau khi gọi hàm: " + java.util.Arrays.toString(originalArray));
        System.out.println("-> Array BỊ THAY ĐỔI (pass by reference)\n");
    }

    public static void modifyArray(int[] array) {
        // Stack: array (reference COPY trỏ đến cùng array object trong heap)
        System.out.println("  Trong hàm, array ban đầu: " + java.util.Arrays.toString(array));

        // Thay đổi elements trong heap
        array[0] = 999;
        array[4] = 888;

        System.out.println("  Trong hàm, array sau khi đổi: " + java.util.Arrays.toString(array));
    }

    // =================== 5. STRING - SPECIAL CASE ===================
    public static void testStringSpecialCase() {
        System.out.println("5. STRING - SPECIAL CASE (IMMUTABLE):");

        String originalString = "Hello";
        System.out.println("Trước khi gọi hàm: originalString = " + originalString);

        // String là object nhưng IMMUTABLE
        modifyString(originalString);

        System.out.println("Sau khi gọi hàm: originalString = " + originalString);
        System.out.println("-> String KHÔNG thay đổi (immutable)\n");
    }

    public static void modifyString(String str) {
        // Stack: str (reference COPY)
        System.out.println("  Trong hàm, str ban đầu: " + str);

        // String concatenation tạo object MỚI, không modify object cũ
        str = str + " World";

        System.out.println("  Trong hàm, str sau khi đổi: " + str);
        // Original String object vẫn không đổi vì immutable!
    }

    // =================== 6. WRAPPER CLASS - SPECIAL CASE ===================
    public static void testWrapperClassSpecialCase() {
        System.out.println("6. WRAPPER CLASSES - SPECIAL CASE (IMMUTABLE):");

        Integer originalInteger = 100;
        System.out.println("Trước khi gọi hàm: originalInteger = " + originalInteger);

        // Wrapper classes là objects nhưng IMMUTABLE
        modifyWrapperClass(originalInteger);

        System.out.println("Sau khi gọi hàm: originalInteger = " + originalInteger);
        System.out.println("-> Integer KHÔNG thay đổi (immutable)\n");
    }

    public static void modifyWrapperClass(Integer num) {
        // Stack: num (reference COPY)
        System.out.println("  Trong hàm, num ban đầu: " + num);

        // Assignment tạo reference đến object MỚI
        num = 200;

        System.out.println("  Trong hàm, num sau khi đổi: " + num);
        // Original Integer object vẫn không đổi!
    }

    // =================== 7. MULTIPLE REFERENCES ===================
    public static void testMultipleReferences() {
        System.out.println("7. MULTIPLE REFERENCES TO SAME OBJECT:");

        Person person = new Person("Eva", 28);

        System.out.println("Trước khi gọi hàm:");
        System.out.println("  person = " + person);

        // Truyền cùng object qua 2 parameters
        modifyTwoReferences(person, person);

        System.out.println("Sau khi gọi hàm:");
        System.out.println("  person = " + person);
        System.out.println("-> Cùng object bị modify 2 lần!\n");
    }

    public static void modifyTwoReferences(Person p1, Person p2) {
        // Stack: p1, p2 (2 reference COPYs nhưng trỏ đến CÙNG object)
        System.out.println("  Trong hàm:");
        System.out.println("    p1 == p2: " + (p1 == p2)); // true - cùng object

        p1.setAge(p1.getAge() + 1);    // Modify qua p1
        p2.setAge(p2.getAge() + 1);    // Modify qua p2 - cùng object!

        System.out.println("    Sau khi modify: " + p1);
    }

    // =================== 8. ĐỂ THAY ĐỔI PRIMITIVE - DÙNG WRAPPER TRONG ARRAY ===================
    public static void demonstrateModifyingPrimitive() {
        System.out.println("8. CÁCH ĐỂ 'MODIFY' PRIMITIVE:");

        // Cách 1: Dùng array
        int[] value = {10};
        System.out.println("Trước: value[0] = " + value[0]);

        modifyPrimitiveViaArray(value);

        System.out.println("Sau: value[0] = " + value[0]);
        System.out.println("-> Primitive đã được 'modify' qua array!\n");

        // Cách 2: Dùng wrapper trong object
        IntegerWrapper wrapper = new IntegerWrapper(20);
        System.out.println("Trước: wrapper.value = " + wrapper.value);

        modifyPrimitiveViaWrapper(wrapper);

        System.out.println("Sau: wrapper.value = " + wrapper.value);
        System.out.println("-> Primitive đã được 'modify' qua wrapper object!");
    }

    public static void modifyPrimitiveViaArray(int[] arr) {
        arr[0] = 999; // Modify array element (trong heap)
    }

    public static void modifyPrimitiveViaWrapper(IntegerWrapper wrapper) {
        wrapper.value = 888; // Modify field trong object (heap)
    }

    // Helper class để wrap primitive
    static class IntegerWrapper {
        int value;

        IntegerWrapper(int value) {
            this.value = value;
        }
    }
}

// =================== SUPPORTING CLASSES ===================

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}

/*
=================== TÓM TẮT PARAMETER PASSING ===================

JAVA LUÔN LUÔN PASS BY VALUE, NHƯNG:

1. PRIMITIVE TYPES:
   ✓ Value được COPY vào stack của method
   ✓ Thay đổi trong method KHÔNG ảnh hưởng original
   ✓ Ví dụ: int, double, boolean, char...

2. OBJECT REFERENCES:
   ✓ Reference (địa chỉ) được COPY vào stack
   ✓ Vẫn trỏ đến CÙNG object trong heap
   ✓ Thay đổi object -> ảnh hưởng original
   ✓ Gán reference mới -> KHÔNG ảnh hưởng original

3. ARRAYS:
   ✓ Array reference được COPY
   ✓ Trỏ đến cùng array object trong heap
   ✓ Thay đổi elements -> ảnh hưởng original

4. STRINGS:
   ✓ String reference được COPY
   ✓ Nhưng String IMMUTABLE -> không thể thay đổi
   ✓ Concatenation tạo object mới

5. WRAPPER CLASSES:
   ✓ Reference được COPY
   ✓ Nhưng Wrapper classes IMMUTABLE
   ✓ Assignment tạo object mới

6. ĐỂ "MODIFY" PRIMITIVE:
   ✓ Dùng array: int[] arr = {value}
   ✓ Dùng wrapper object: class IntWrapper { int value; }
   ✓ Return value từ method

KẾT LUẬN:
- Java KHÔNG có pass by reference thật sự
- Tất cả đều là pass by value
- Với objects: value là reference (địa chỉ)
- Hiểu rõ sự khác biệt giữa reference và object!
*/