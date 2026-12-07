class Faktorenfinden {
   
  public  void primfaktoren ( int n){
    
  
        int[][] Primzahlen =new int[2][n/2];
        int m=n;
        int wievielterprimfaktor=0;

        for(int i=2; i<= Math.sqrt(n); i++){
            for(; m % i == 0;){
                Primzahlen[0][wievielterprimfaktor]=i;
                Primzahlen[1][wievielterprimfaktor]=1;
                m=m/i;
                while(m % i == 0){
                    Primzahlen[1][wievielterprimfaktor]=Primzahlen[1][wievielterprimfaktor]+1;
                    m=m/i;
                }

                wievielterprimfaktor=wievielterprimfaktor+1;

            }
        }

        for(int i = 0; i < Primzahlen.length && Primzahlen[0][i]>0 ; i++){
            System.out.print(Primzahlen[0][i] + "^"  +  Primzahlen[1][i]   );
        };
        
   }

   
}


