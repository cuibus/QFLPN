class Complex {
    public double re, im;
    public Complex(double re, double im) {this.re = re; this.im = im;}
   // public static Complex UnitaryComplex(double re) { return new Complex(re, Math.sqrt(1-re*re)); }
    public static Complex mul(Complex a, Complex b) {
        return new Complex(a.re*b.re - a.im*b.im, a.re*b.im + a.im*b.re);
    }
    public String toString() { return "(" + String.format("%.3f",re) + "," + String.format("%.3f",im) + ")"; }
}

class C3qbits {
    public Complex[] c = new Complex[8];
    public C3qbits() {for (int i=0;i<8;i++) c[i] = new Complex(0, 0);}
    public static C3qbits getRandomCoef3qbits() {
        C3qbits c3qbits = new C3qbits();
        // generate 8 complex coefficients such that sum of all squares is 1: generate random, then normalize
        for (int i = 0; i < 8; i++) {
            c3qbits.c[i] = new Complex(Math.random(), Math.random());
        }
        c3qbits.normalize();

        return c3qbits;
    }
    public void normalize(){
        double sumSq = 0;
        for (int i = 0; i < 8; i++) {
            sumSq = sumSq + c[i].re*c[i].re + c[i].im*c[i].im;
        }
        for (int i = 0; i < 8; i++) {
            c[i].re = c[i].re/Math.sqrt(sumSq);
            c[i].im = c[i].im/Math.sqrt(sumSq);
        }
    }

    public static double getDiff(C3qbits c1, C3qbits c2) {
        double diff = 0;
        for (int i = 0; i < 8; i++) {
            diff = diff + Math.abs(c1.c[i].re - c2.c[i].re) + Math.abs(c1.c[i].im - c2.c[i].im);
        }
        return diff;
    }

    public String toString(){
        String ret = "";
        double sumsq = 0;
        for (int i = 0; i < c.length; i++) {
            ret += ((i<c.length-1)? " ":" ") + c[i].toString();
            sumsq += c[i].re*c[i].re + c[i].im*c[i].im;

        }
        return ret + " modul [" + sumsq + "]";
    }
}