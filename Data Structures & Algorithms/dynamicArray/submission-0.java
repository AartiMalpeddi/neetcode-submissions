class DynamicArray {
    int array[];
    int capacity;
    public DynamicArray(int capacity) {
        this.capacity=capacity;
        array=new int[capacity];
    }

    public int get(int i) {
        return array[i];
    }

    public void set(int i, int n) {
        array[i]=n;
    }
    int size=0;
    public void pushback(int n) {
        if(size==capacity) resize();
        array[size]=n;
        size++;
    }

    public int popback() {
        size--;
        return array[size];
    }

    private void resize() {
        capacity=capacity*2;
        int newArray[]=new int[capacity];
        System.arraycopy(array,0,newArray,0,size);
        array=newArray; 
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return capacity;
    }
}
