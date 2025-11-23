import org.jgap.FitnessFunction;
import org.jgap.IChromosome;
import org.jgap.impl.IntegerGene;

public class QFLPNitnessFunction extends FitnessFunction {

    public double evaluate(IChromosome chr) {
        int[][] matrix = Mapping(chr);
        double fitness = 0;

        for (int t = 0; t < Main.optimizationHorizon; t++) {
            //calculate the output according to the matrix
            C3qbits ycalc = new C3qbits();
            for (int i = 0; i < 8; i++) {
                for (int j = 0; j < 8; j++) {
                    ycalc.c[matrix[i][j]] = Complex.mul(Main.x1[t].c[i], Main.x2[t].c[j]);
                }
            }
            ycalc.normalize();

            // check ycalc against Main.y
            fitness = fitness + C3qbits.getDiff(ycalc, Main.y[t]);
        }
        return fitness;
    }

    public int[][] Mapping(IChromosome chr) {
        int[][] matrix = new int[8][8];
        for (int i = 0; i < 8; i++)
            for (int j = 0; j < 8; j++) {
                matrix[i][j] = ((IntegerGene) (chr.getGene(i * 8 + j))).intValue();
            }
        return matrix;
    }

    public String toStringMatrix(IChromosome chr) {
        int[][] matrix = Mapping(chr);
        String ret = "";
        for (int i=0;i<8;i++){
            for (int j=0;j<8;j++){
                ret += "|"+ matrix[i][j] + ">"+ " ";
            }
            ret += "\n";
        }
        return ret;
    }
}