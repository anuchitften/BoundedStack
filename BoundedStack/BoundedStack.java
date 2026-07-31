import java.util.*;

/**
 * BoundedStack คือที่เก็บข้อมูลได้สูงสุดตามความจุที่กําหนดตอนสร้าง
 */
public class BoundedStack {

    // elements เป็น private ทำให้ภายนอกเข้าถึงไม่ได้
    private final List<String> elements;
    // capacity รับค่าสูงสุดใน stack
    private final int capacity;

    // AF = elements แทน Stack ที่เก็บข้อมูลชนิด String
    //      โดยสมาชิกตัวสุดท้ายของ elements คือ Top ของ Stack
    //
    // RI = elements != null
    //      elements ต้องไม่มีสมาชิกที่เป็น null
    //      elements.size() >= 0 && elements.size() <= capacity

    /**
     * สร้าง Stack ใหม่ที่ยังว่างอยู่
     * @param capacity ความจุstackสูงสุด
     * @throws IllegalArgumentException ถ้า capacityเป็น 0
     */
    public BoundedStack(int capacity){
        if(capacity <= 0){
            throw new IllegalArgumentException("Capacity must be greater than 0");
        }
        this.elements = new ArrayList<>();
        this.capacity = capacity;
        checkRep();
    }

    /**
     * ตรวจสอบว่า Stack ว่าเต็มมั้ย
     * @return true ถ้าเต็ม, false ถ้ายังไม่เต็ม
     */
    public boolean isFull(){
        checkRep();
        return elements.size() == capacity;
    }

    /**
     * ตรวจสอบ Stack ว่าว่างมั้ย
     * @return true ถ้าว่าง,false ถ้าไม่ว่าง
     */
    public boolean isEmpty() {
        checkRep();
        return elements.isEmpty();
    }

    /**
     * คืนค่าสมาชิกใน Stack
     * @return จำนวนสมาชิกปัจจุบัน
     */
    public int size() {
        checkRep();
        return elements.size();
    }

    /**
     * เพิ่มข้อมูลลงบนสุดของ Stack
     * @param name_elements ข้อมูลที่ต้องเพิ่ม
     * @throws IllegalArgumentException ถ้าข้อมูลเป็น null
     * @throws IllegalStateException ถ้า Stack เต็ม
     */
    public void push(String name_elements){
        checkRep();
        if (name_elements == null) {
            throw new IllegalArgumentException("Element cannot be null");
        }
        if(isFull()){
            throw new IllegalStateException("Stack is Full");
        }
        elements.add(name_elements);
        checkRep();
    }

    /**
    * สร้าง Stack ใหม่ที่มีข้อมูลเหมือนกับ Stack ปัจจุบัน
    * โดยไม่เปลี่ยนแปลง Stack เดิม
    * @return Stack ใหม่ที่เป็นสำเนาของ Stack ปัจจุบัน
    */
    public BoundedStack copy() {
    checkRep();
    BoundedStack newStack = new BoundedStack(this.capacity);

    for (String element : this.elements) {
        newStack.elements.add(element);
    }

    newStack.checkRep();
    return newStack;
    }
    /**
     * ตรวจสอบ Representation Invariant
     */
    private void checkRep() {
        assert elements != null : "elements list must not be null";
        assert elements.size() <= capacity : "Stack size exceeds capacity";
        assert !elements.contains(null) : "Stack contains null element";
    }

    /**
     * คืนค่าข้อมูลบนสุดของ Stack โดยไม่ลบออก
     * @return ข้อมูลบนสุดของ Stack
     * @throws IllegalStateException ถ้า Stack ว่าง
     */
    public String peek(){
        checkRep();
        if(elements.isEmpty()){
            throw new IllegalStateException("Stack is Empty");
        }
        checkRep();
        return elements.get(elements.size()-1);
    }

    /**
     * นำข้อมูลบนสุดออกจาก Stack
     * @return ข้อมูลบนสุดที่ถูกนำออก
     * @throws IllegalStateException ถ้า Stack ว่าง
     */
    public String pop(){
        checkRep();
        if(elements.isEmpty()){
            throw new IllegalStateException("Stack is Empty");
        }
        String result = elements.remove(elements.size() - 1);
        checkRep();
        return result;
    }
}
