package h3;

public class H3_main {
	public static void main(String[] args) {
       
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 4}; 
        int[] c = {1, 3, 2}; 
        int[] d = {1, 2};    
        int[] e = {1, 2, 3};
        int[] f = {1, 1, 2}; 

        System.out.println("a vs c = " + compareArraysVal(a, c));
        System.out.println("a vs b = " + compareArraysVal(a, b));
        System.out.println("a vs e = " + compareArraysVal(a, e));
        System.out.println("a vs d = " + compareArraysVal(a, d));
        System.out.println("a vs f = " + compareArraysVal(a, f));
        
        
        int[] g = {1, 2, 2};
        int[] h = {1, 1, 2};
        System.out.println("g vs h = " + compareArraysVal(g, h));
    }

   

    public static boolean compareArraysVal(int[] a, int[] b) {
        
      
      
        if (a.length != b.length) {
            return false;
        }

      
        for (int i = 0; i < a.length; i++) {
            
            int aktuelleZahl = a[i];
            
            int anzahlInA = 0;
            for (int j = 0; j < a.length; j++) {
                if (a[j] == aktuelleZahl) {
                    anzahlInA++;
                }
            }

            int anzahlInB = 0;
            for (int k = 0; k < b.length; k++) {
                if (b[k] == aktuelleZahl) {
                    anzahlInB++;
                }
            }

          
            if (anzahlInA != anzahlInB) {
                return false;
            }
        }

       
        return true;
    }

}
