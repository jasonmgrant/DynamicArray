//object is instance of a class
//constructor is where you initinal the object, are special method where you initilize an object

class DynamicArray{

    private int[] data;
    private int size = 0;


    public DynamicArray(int initialCapacity){
        data = new int[initialCapacity];

    }

    public void printElement(){
        for(int i = 0; i < size; i++){
            System.out.print(data[i] + " ") ;

        }

        System.out.println("");
    }

    public void insert(int value){
        if(size == data.length){
            int[] newData = new int[data.length * 2];
            for(int i = 0; i < data.length; i++){
                newData[i] = data[i];
            }
            data  = newData;
        }
        data[size++] = value;
    }

    public class MainArray{

        public static void main(String [] args){
            DynamicArray dynamicArr1 = new DynamicArray(3);

            dynamicArr1.insert(10);
            dynamicArr1.insert(13);
            dynamicArr1.insert(3);
            dynamicArr1.insert(50);
            dynamicArr1.printElement();
        }
    }
}