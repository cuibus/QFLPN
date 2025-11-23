import org.jgap.*;
import org.jgap.impl.DefaultConfiguration;
import org.jgap.impl.IntegerGene;

public class Main {
    public static final int optimizationHorizon = 30;
    private static C3qbits[] getRandomTestData(){
        C3qbits[] data = new C3qbits[optimizationHorizon];
        for (int i=0;i<optimizationHorizon;i++) {
            data[i] = C3qbits.getRandomCoef3qbits();
        }
        return data;
    }
    public static final C3qbits[] x1 = getRandomTestData();
    public static final C3qbits[] x2 = getRandomTestData();
    public static final C3qbits[] y = getRandomTestData();


    private static final int MAX_ALLOWED_EVOLUTIONS = 200;
    public static void main(String[] args) throws InvalidConfigurationException {
//        System.out.println("X1:");
//        for (int i=0;i<optimizationHorizon;i++)
//            System.out.println(x1[i].toString());
        Configuration conf = new DefaultConfiguration();
        Configuration.resetProperty(Configuration.PROPERTY_FITEVAL_INST);
        conf.setFitnessEvaluator(new DeltaFitnessEvaluator());//low value for fitness = better
        conf.setPreservFittestIndividual(true);
        conf.setKeepPopulationSizeConstant(true);

        QFLPNitnessFunction ff = new QFLPNitnessFunction();
        conf.setFitnessFunction(ff);
        int nrGenes = 64;
        IChromosome sampleChromosome = new Chromosome(conf, new IntegerGene(conf, 0, 7), nrGenes);
        conf.setSampleChromosome(sampleChromosome);
        conf.setPopulationSize(3000);
        Genotype population = Genotype.randomInitialGenotype(conf);
        for (int i = 0; i < MAX_ALLOWED_EVOLUTIONS; i++) {
            population.evolve();
            IChromosome bestChrSoFar = population.getFittestChromosome();
            System.out.println(i + ". " +
                    "Fitness: " + bestChrSoFar.getFitnessValue() + ", " +
                    "solution:\n" + ff.toStringMatrix(bestChrSoFar));
        }
    }
}


