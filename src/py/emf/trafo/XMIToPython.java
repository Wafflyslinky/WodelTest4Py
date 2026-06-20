package py.emf.trafo;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;

import mutator.wodeltest.WodelTest4Py.WodelTest;
import py.emf.util.EmfUtil;
import py.emf.util.Py2Code;
import wodel.utils.manager.ModelManager;

public class XMIToPython {
	public static WodelTest wt = new WodelTest();
	public static String path = ModelManager.getWorkspaceAbsolutePath(XMIToPython.class);

	// Cached ResourceSet with python.ecore pre-loaded — avoids reloading the metamodel per mutant
	private static ResourceSet cachedRS = null;

	private static synchronized ResourceSet getRS() throws Exception {
		if (cachedRS == null) {
			cachedRS = EmfUtil.newResourceSet();
			EmfUtil.loadEcore(cachedRS, path + "/data/model/python.ecore");
		}
		return cachedRS;
	}

	public static String execXMIToPython(String inModel) throws Exception {
		ResourceSet rs = getRS();
		Resource r;
		synchronized (rs) {
			r = EmfUtil.loadInstance(rs, inModel);
		}

		List<String> program = new ArrayList<String>();
		r.getContents().forEach(o -> program.add(Py2Code.toPython(o)));
		synchronized (rs) {
			rs.getResources().remove(r); // free instance resource, keep ecore
		}
		r.unload();
		StringBuilder sb = new StringBuilder();
		for (String line : program) sb.append(line).append("\n");
		String ret = sb.toString();
		return !ret.isEmpty() ? ret.substring(0, ret.length() - 1) : ret;
	}
 
	public static void main(String[] args) throws Exception {
		//String ecore = path + "/data/model/python.ecore";
		//String inModel = path + "/data/out/additionFunctionOut/aor/Output0.model";
		String inModelFolder = path + "/data/model/";
		
		File inModelFolderFile = new File(inModelFolder);
		if (inModelFolderFile.exists() && inModelFolderFile.isDirectory()) {
			File[] inModelFiles = inModelFolderFile.listFiles();
			if (inModelFiles != null && inModelFiles.length > 0) {
				for (File inModelFile : inModelFiles) {
					if (inModelFile.exists() && inModelFile.isFile()) {
						if (inModelFile.getName().endsWith(".model")) {
							String inModelFilePath = inModelFolder + inModelFile.getName();
							System.out.println("---- processing: " + inModelFile.getName());
							String py = execXMIToPython(inModelFilePath);
							String pyModelFilePath = inModelFilePath.replace(".model", ".py");
							File pyModelFile = new File(pyModelFilePath);
							FileWriter fw = new FileWriter(pyModelFile);
							fw.write(py);
							fw.close();
						}
					}
				}
			}
		}
		
		String outModelFolder = path + "/data/out/";
		
		File outModelFolderFile = new File(outModelFolder);
		if (outModelFolderFile.exists() && outModelFolderFile.isDirectory()) {
			File[] outModelFiles = outModelFolderFile.listFiles();
			if (outModelFiles != null && outModelFiles.length > 0) {
				for (File outModelFile : outModelFiles) {
					if (outModelFile.exists() && outModelFile.isDirectory()) {
						File[] outModelOperators = outModelFile.listFiles();
						if (outModelOperators != null && outModelOperators.length > 0) {
							for (File outModelOperator : outModelOperators) {
								if (outModelOperator.exists() && outModelOperator.isDirectory()) {
									File[] outModelMutants = outModelOperator.listFiles();
									if (outModelMutants != null && outModelMutants.length > 0) {
										for (File outModelMutant : outModelMutants) {
											if (outModelMutant.exists() && outModelMutant.isFile() && outModelMutant.getName().endsWith(".model")) {
												String outModelMutantPath = outModelFolder + outModelFile.getName() + "/" + outModelOperator.getName() + "/" + outModelMutant.getName(); 
												System.out.println("---- processing: " + outModelFile.getName() + "/" + outModelOperator.getName() + "/" + outModelMutant.getName());
												String py = execXMIToPython(outModelMutantPath);
												String pyModelFilePath = outModelMutantPath.replace(".model", ".py");
												File pyModelFile = new File(pyModelFilePath);
												FileWriter fw = new FileWriter(pyModelFile);
												fw.write(py);
												fw.close();
											}
										}
									}
								}
							}
						}
					}
				}
			}
		}
		

	}
}
