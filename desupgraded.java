import java.util.*;

public class SDES {

    int[] key = {1,0,1,0,0,0,0,0,1,0};
    int[] P10 = {3,5,2,7,4,10,1,9,8,6};
    int[] P8  = {6,3,7,4,8,5,10,9};

    int[] IP = {2,6,3,1,4,8,5,7};
    int[] IP1 = {4,1,3,5,7,2,8,6};
    int[] EP = {4,1,2,3,2,3,4,1};
    int[] P4 = {2,4,3,1};

    int[][] S0 = {{1,0,3,2},{3,2,1,0},{0,2,1,3},{3,1,3,2}};
    int[][] S1 = {{0,1,2,3},{2,0,1,3},{3,0,1,0},{2,1,0,3}};

    int[] K1 = new int[8], K2 = new int[8];

    // LEFT SHIFT
    int[] shift(int[] a) {
        return new int[]{a[1],a[2],a[3],a[4],a[0]};
    }

    // KEY GENERATION
    void generateKeys() {
        int[] temp = new int[10];
        for(int i=0;i<10;i++) temp[i]=key[P10[i]-1];

        int[] L = Arrays.copyOfRange(temp,0,5);
        int[] R = Arrays.copyOfRange(temp,5,10);

        L = shift(L); R = shift(R);
        for(int i=0;i<5;i++){ temp[i]=L[i]; temp[i+5]=R[i]; }
        for(int i=0;i<8;i++) K1[i]=temp[P8[i]-1];

        L = shift(L); R = shift(R);
        for(int i=0;i<5;i++){ temp[i]=L[i]; temp[i+5]=R[i]; }
        for(int i=0;i<8;i++) K2[i]=temp[P8[i]-1];
    }

    // XOR
    int[] xor(int[] a,int[] b){
        int[] r=new int[a.length];
        for(int i=0;i<a.length;i++) r[i]=a[i]^b[i];
        return r;
    }

    // FUNCTION fk
    int[] fk(int[] in,int[] key){
        int[] L=Arrays.copyOfRange(in,0,4);
        int[] R=Arrays.copyOfRange(in,4,8);

        int[] ep=new int[8];
        for(int i=0;i<8;i++) ep[i]=R[EP[i]-1];

        int[] x = xor(ep,key);

        int row = x[0]*2 + x[3];
        int col = x[1]*2 + x[2];
        int val1 = S0[row][col];

        row = x[4]*2 + x[7];
        col = x[5]*2 + x[6];
        int val2 = S1[row][col];

        int[] s = {
            val1/2, val1%2,
            val2/2, val2%2
        };

        int[] p4 = new int[4];
        for(int i=0;i<4;i++) p4[i]=s[P4[i]-1];

        int[] left = xor(L,p4);

        return new int[]{left[0],left[1],left[2],left[3],
                         R[0],R[1],R[2],R[3]};
    }

    // SWAP
    int[] swap(int[] a){
        return new int[]{a[4],a[5],a[6],a[7],
                         a[0],a[1],a[2],a[3]};
    }

    // ENCRYPT
    int[] encrypt(int[] pt){
        int[] ip=new int[8];
        for(int i=0;i<8;i++) ip[i]=pt[IP[i]-1];

        ip = fk(ip,K1);
        ip = swap(ip);
        ip = fk(ip,K2);

        int[] ct=new int[8];
        for(int i=0;i<8;i++) ct[i]=ip[IP1[i]-1];
        return ct;
    }

    // DECRYPT
    int[] decrypt(int[] ct){
        int[] ip=new int[8];
        for(int i=0;i<8;i++) ip[i]=ct[IP[i]-1];

        ip = fk(ip,K2);
        ip = swap(ip);
        ip = fk(ip,K1);

        int[] pt=new int[8];
        for(int i=0;i<8;i++) pt[i]=ip[IP1[i]-1];
        return pt;
    }

    public static void main(String[] args) {
        SDES s = new SDES();
        s.generateKeys();

        int[] pt = {1,0,0,1,0,1,1,1};

        int[] ct = s.encrypt(pt);
        int[] dt = s.decrypt(ct);

        System.out.println("Cipher:");
        for(int i:ct) System.out.print(i+" ");

        System.out.println("\nDecrypted:");
        for(int i:dt) System.out.print(i+" ");
    }
}