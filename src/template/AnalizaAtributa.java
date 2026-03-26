package template;

import weka.attributeSelection.InfoGainAttributeEval;
import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;


public class AnalizaAtributa {
	public static void main (String[] args) {
		try {
			Instances data=DataSource.read("C:\\Users\\Acim\\eclipse-workspace\\Projekat\\datasetovi\\chess_krk_svi_atributi.arff");
			data.setClassIndex(data.numAttributes()-1);
			InfoGainAttributeEval info= new InfoGainAttributeEval();
			info.buildEvaluator(data);
			
			for(int i=0;i<data.numAttributes();i++) {
				double dobijeninfo=info.evaluateAttribute(i);
				System.out.println("Atribut:"+data.attribute(i).name()+ "| info:"+dobijeninfo);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
