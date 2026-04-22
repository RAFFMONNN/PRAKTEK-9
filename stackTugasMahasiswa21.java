public class stackTugasMahasiswa21 {

    mahasiswa21[] stack;
    int top;
    int size;

    public stackTugasMahasiswa21(int size) {
        this.size = size;
        stack = new mahasiswa21[size];
        top = -1;
    }

    public boolean isFull() {
        if (top == size -1) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isEmpty() {
        if(top == -1) {
            return true;
        } else {
            return false;
        }
    }

    public void push(mahasiswa21 mhs) {
        if(!isFull()) {
            top++;
            stack[top] = mhs;
        } else {
            System.out.println("Stack penuh! tidak bisa menambahkan tugas lagi.");
        }
    }

    public mahasiswa21 pop() {
        if (!isEmpty()) {
            mahasiswa21 m = stack[top];
            top--;
            return m;
        } else {
            System.out.println("Stack kosong! tidak ada tugas untuk dinilai.");
            return null;
        }
    }

    public mahasiswa21 peek() {
        if(!isEmpty()) {
            return stack[top];
        } else {
            System.out.println("Stack kosong! tidak ada tugas yang dikumpulkan");
            return null;
        }
    }

    public void print() {
        for(int i = 0; i<= top; i++) {
            System.out.println(stack[i].nama + "\t" + stack[i].nim + "\t" + stack[i].kelas);
        }
        System.out.println("");
    }
    
}
