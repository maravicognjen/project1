package template;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Random;
import java.util.Scanner;

import weka.classifiers.Evaluation;
import weka.classifiers.rules.JRip;
import weka.classifiers.trees.J48;
import weka.core.Instances;

public class Analiza {
	public static void main(String[] args) {
		try {
			Scanner skener = new Scanner(System.in);
		    System.out.print("Unesite putanju do ARFF fajla: ");
		    String filePath = skener.nextLine();
			BufferedReader in=new BufferedReader(new FileReader(filePath));
			Instances data = new Instances(in);
			in.close();
			data.setClassIndex(data.numAttributes()-1);
			Random ranodm=new Random(1);
			
			J48 j48=new J48();
			Evaluation j48Evaluacija= new Evaluation(data);
			j48Evaluacija.crossValidateModel(j48, data, 10, ranodm);
			System.out.println("rezultati j48;");
			System.out.println(j48Evaluacija.toSummaryString());
			System.out.println(j48Evaluacija.toClassDetailsString());
			System.out.println(j48Evaluacija.toMatrixString());
			
			JRip jrip=new JRip();
			Evaluation jripEvaluacija=new Evaluation(data);
			jripEvaluacija.crossValidateModel(jrip, data, 10, ranodm);
			System.out.println("rezultati jrip;");
			System.out.println(jripEvaluacija.toSummaryString());
			System.out.println(jripEvaluacija.toClassDetailsString());
			System.out.println(jripEvaluacija.toMatrixString());
			skener.close();
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
