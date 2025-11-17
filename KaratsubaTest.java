import java.math.BigInteger;
import java.math.*;

public class KaratsubaTest {

    static BigInteger TEN=new BigInteger("10");

    static BigInteger karatsuba(BigInteger x, BigInteger y) {

        if(x.compareTo(TEN)<=0||y.compareTo(TEN)<=0)
        {
            return x.multiply(y);
        }

        int length=Math.max(x.toString().length(),y.toString().length());
        int hl=length/2;
        
        BigInteger a=x.divide(TEN.pow(hl));
        BigInteger b=x.mod(TEN.pow(hl));
        BigInteger c=y.divide(TEN.pow(hl));
        BigInteger d=y.mod(TEN.pow(hl));

        BigInteger m1=a.multiply(c);
        BigInteger m2=b.multiply(d);
        BigInteger m3=karatsuba(a.add(b), c.add(d)).subtract(m1).subtract(m2);


        BigInteger ex1=TEN.pow(hl*2);
        BigInteger ex2=TEN.pow(hl);
        

        return (m1.multiply(ex1)).add(m3.multiply(ex2)).add(m2); 
    }

    public static void main(String[] args) {

        // ---------- TEST CASE 1 ----------
        BigInteger a1 = new BigInteger("1234");
        BigInteger b1 = new BigInteger("5678");
        System.out.println("TC1: karatsuba(" + a1 + ", " + b1 + ") = " + karatsuba(a1, b1));

        // ---------- TEST CASE 2 ----------
        BigInteger a2 = new BigInteger("987654321");
        BigInteger b2 = new BigInteger("123456789");
        System.out.println("TC2: karatsuba(" + a2 + ", " + b2 + ") = " + karatsuba(a2, b2));

        // ---------- TEST CASE 3 ----------
        BigInteger a3 = new BigInteger("999999999999999999");
        BigInteger b3 = new BigInteger("888888888888888888");
        System.out.println("TC3: karatsuba(" + a3 + ", " + b3 + ") = " + karatsuba(a3, b3));

        // ---------- TEST CASE 4 ----------
        BigInteger a4 = new BigInteger("12345678901234567890");
        BigInteger b4 = new BigInteger("98765432109876543210");
        System.out.println("TC4: karatsuba(" + a4 + ", " + b4 + ") = " + karatsuba(a4, b4));

        // ---------- TEST CASE 5 ----------
        BigInteger a5 = new BigInteger("31415926535897932384626433832795");
        BigInteger b5 = new BigInteger("27182818284590452353602874713526");
        System.out.println("TC5: karatsuba(" + a5 + ", " + b5 + ") = " + karatsuba(a5, b5));

        // ---------- TEST CASE 6 ----------
        BigInteger a6 = new BigInteger("123456789");
        BigInteger b6 = new BigInteger("0");
        System.out.println("TC6: karatsuba(" + a6 + ", " + b6 + ") = " + karatsuba(a6, b6));

        // ---------- TEST CASE 7 ----------
        BigInteger a7 = new BigInteger("1");
        BigInteger b7 = new BigInteger("999999999999999999999999999");
        System.out.println("TC7: karatsuba(" + a7 + ", " + b7 + ") = " + karatsuba(a7, b7));

        // ---------- TEST CASE 8 ----------
        BigInteger a8 = new BigInteger("123456789123456789123456789");
        BigInteger b8 = new BigInteger("987654321987654321987654321");
        System.out.println("TC8: karatsuba(" + a8 + ", " + b8 + ") = " + karatsuba(a8, b8));

        // ---------- TEST CASE 9 ----------
        BigInteger a9 = new BigInteger("11111111111111111111");
        BigInteger b9 = new BigInteger("22222222222222222222");
        System.out.println("TC9: karatsuba(" + a9 + ", " + b9 + ") = " + karatsuba(a9, b9));

        // ---------- TEST CASE 10 ----------
        BigInteger a10 = new BigInteger("3141592653");
        BigInteger b10 = new BigInteger("2718281828");
        System.out.println("TC10: karatsuba(" + a10 + ", " + b10 + ") = " + karatsuba(a10, b10));
    }
}
