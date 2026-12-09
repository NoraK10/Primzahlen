class Faktorenfinden {
    static int[][] Primzahlen;
    public static void main(String[] args){
     int k = 5;
     
        try{        k=Integer.parseInt(args[0]);} catch(Exception e){};
     
        primfaktoren(k);

        
    }

  public static  void primfaktoren ( int n){
    
  
        int[][] Primzahlen =new int[2][(n/2)];
        for(int j=0;j<n/2; j++){
            Primzahlen[0][j]=0;
            Primzahlen[1][j]=0;
        }
        int m=n;
        int wievielterprimfaktor=0;

        for(int i=2; i<= n; i++){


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
        for(int i = 0; i < n/2 && Primzahlen[0][i]>0 ; i++){
            System.out.print(Primzahlen[0][i] + "^"  +  Primzahlen[1][i] +", "  );}
        
        
   }


   
}


