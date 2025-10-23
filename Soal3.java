public class Soal3 {
    public static void main(String[] args) {
        String[] nama = {"Anjing", "Kucing", "Jerapah", "Singa","Sapi"};
        System.out.println("Hewan dengan huruf lebih dari 4: ");

        for (int i=0; i < nama.length; i++){
            if (nama[i].length() > 4)
            System.out.println(i+1 +  "." + nama[i]);
        }
        
    }
}
