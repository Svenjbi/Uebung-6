package h2;

public class H2_main {
	public static void main(String[] args) {
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 4};
        int[] c = {1, 3, 2}; 
        int[] d = {1, 2};    
        int[] e = {1, 2, 3}; 

        System.out.println("a vs e (Identisch): " + compareArrays(a, e));        
        System.out.println("a vs b (Anderer Wert): " + compareArrays(a, b)); 
        System.out.println("a vs c (Andere Ordnung): " + compareArrays(a, c)); 
        System.out.println("a vs d (Andere Länge): " + compareArrays(a, d)); 
    }


    public static boolean compareArrays(int[] a, int[] b) {
       
        if (a.length != b.length) {
            return false;
        }

      
        for (int i = 0; i < a.length; i++) {
          
            if (a[i] != b[i]) {
              
                return false;
            }
        }

     
        return true;
    }

}
