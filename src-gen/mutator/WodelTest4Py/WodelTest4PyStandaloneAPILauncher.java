package mutator.WodelTest4Py;

import java.util.ArrayList;
import java.util.List;
import wodel.utils.exceptions.AbstractCreationException;
import wodel.utils.exceptions.MaxSmallerThanMinException;
import wodel.utils.exceptions.MetaModelNotFoundException;
import wodel.utils.exceptions.ModelNotFoundException;
import wodel.utils.exceptions.ObjectNoTargetableException;
import wodel.utils.exceptions.ObjectNotContainedException;
import wodel.utils.exceptions.ReferenceNonExistingException;
import wodel.utils.exceptions.WrongAttributeTypeException;
import java.io.IOException;
import java.io.File;
import wodel.utils.manager.IOUtils;
import wodel.utils.manager.MutatorUtils;
import mutator.WodelTest4Py.WodelTest4PyStandaloneAPI;

public class WodelTest4PyStandaloneAPILauncher {
	public static void createMutants(String inputFolder, String outputFolder)
			throws ReferenceNonExistingException, WrongAttributeTypeException, MaxSmallerThanMinException,
			AbstractCreationException, ObjectNoTargetableException, ObjectNotContainedException,
			MetaModelNotFoundException, ModelNotFoundException, IOException {
		String ecoreURI = "C:/eclipse/workspace10/WodelTest4Py/data/model/python.ecore";
		List<String> mutatorNames = new ArrayList<String>();
		mutatorNames.add("WodelTest4Py");
		List<List<String>> operatorNames = new ArrayList<List<String>>();
		List<String> mutatorOperatorNamesWodelTest4Py = new ArrayList<String>();
		mutatorOperatorNamesWodelTest4Py.add("aor_add");
		mutatorOperatorNamesWodelTest4Py.add("aor_sub");
		mutatorOperatorNamesWodelTest4Py.add("aor_div");
		mutatorOperatorNamesWodelTest4Py.add("aor_mult");
		mutatorOperatorNamesWodelTest4Py.add("aor_mod");
		mutatorOperatorNamesWodelTest4Py.add("aor_pow");
		mutatorOperatorNamesWodelTest4Py.add("aor_floordiv");
		mutatorOperatorNamesWodelTest4Py.add("remove_else");
		mutatorOperatorNamesWodelTest4Py.add("ror_lt");
		mutatorOperatorNamesWodelTest4Py.add("ror_lte");
		mutatorOperatorNamesWodelTest4Py.add("ror_gt");
		mutatorOperatorNamesWodelTest4Py.add("ror_gte");
		mutatorOperatorNamesWodelTest4Py.add("ror_eq");
		mutatorOperatorNamesWodelTest4Py.add("ror_noteq");
		mutatorOperatorNamesWodelTest4Py.add("lcr_and");
		mutatorOperatorNamesWodelTest4Py.add("lcr_or");
		mutatorOperatorNamesWodelTest4Py.add("uor_not");
		mutatorOperatorNamesWodelTest4Py.add("uor_uadd");
		mutatorOperatorNamesWodelTest4Py.add("uor_usub");
		mutatorOperatorNamesWodelTest4Py.add("uor_invert");
		mutatorOperatorNamesWodelTest4Py.add("bwor_lshift");
		mutatorOperatorNamesWodelTest4Py.add("bwor_rshift");
		mutatorOperatorNamesWodelTest4Py.add("bwor_bitor");
		mutatorOperatorNamesWodelTest4Py.add("bwor_bitxor");
		mutatorOperatorNamesWodelTest4Py.add("bwor_bitand");
		mutatorOperatorNamesWodelTest4Py.add("bcr_break");
		mutatorOperatorNamesWodelTest4Py.add("bcr_continue");
		operatorNames.add(mutatorOperatorNamesWodelTest4Py);
		String[] arrMutatorNames = new String[mutatorNames.size()];
		mutatorNames.toArray(arrMutatorNames);
		String[][] arrOperatorNames = new String[mutatorNames.size()][];
		int i = 0;
		for (List<String> mutOpNames : operatorNames) {
			String[] arrMutatorOperatorNames = new String[mutOpNames.size()];
			mutOpNames.toArray(arrMutatorOperatorNames);
			arrOperatorNames[i] = arrMutatorOperatorNames;
			i++;
		}
		String inputWodelFolder = "C:/eclipse/workspace10/WodelTest4Py/data/model";
		if (!inputFolder.equals(inputWodelFolder)) {
			IOUtils.deleteFolder(inputWodelFolder, "model");
		}
		File seedWodelFolder = new File(inputWodelFolder);
		File inputCustomizedFolder = new File(inputFolder);
		try {
			IOUtils.copyFolder(inputCustomizedFolder, seedWodelFolder, "model");
		} catch (IOException e1) {
			e1.printStackTrace();
		}
		File projectFolder = new File(
				WodelTest4PyStandaloneAPI.class.getProtectionDomain().getCodeSource().getLocation().getPath());
		List<String> mutatorList = MutatorUtils.getMutators(projectFolder.listFiles());
		String outputWodelFolder = WodelTest4PyStandaloneAPI.class.getProtectionDomain().getCodeSource().getLocation()
				.getPath() + "data/out";
		IOUtils.deleteFolder(outputWodelFolder, "model", mutatorList);
		i = 0;
		WodelTest4PyStandaloneAPI.createMutants(arrOperatorNames[i]);
		i++;
		File mutantWodelFolder = new File(outputWodelFolder);
		File outputCustomizedFolder = new File(outputFolder);
		try {
			IOUtils.copyFolder(mutantWodelFolder, outputCustomizedFolder, "model", mutatorList);
		} catch (IOException e1) {
			e1.printStackTrace();
		}
		System.out.println("Complete mutant generation process finished.");
	}

	public static void main(String[] args) throws ReferenceNonExistingException, WrongAttributeTypeException,
			MaxSmallerThanMinException, AbstractCreationException, ObjectNoTargetableException,
			ObjectNotContainedException, MetaModelNotFoundException, ModelNotFoundException, IOException {
		if (args.length != 2) {
			System.out.println("Use: args[0] = inputFolder; args[1] = outputFolder");
			return;
		}
		createMutants(args[0], args[1]);
	}
}
