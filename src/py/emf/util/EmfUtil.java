package py.emf.util;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.*;
import org.eclipse.emf.ecore.resource.*;
import org.eclipse.emf.ecore.resource.impl.*;
import org.eclipse.emf.ecore.xmi.XMIResource;
import org.eclipse.emf.ecore.xmi.impl.*;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class EmfUtil {
	public static final String PY_NSURI = "http://www.python.org/pythonast/3.14";

	public static ResourceSet newResourceSet() {
		ResourceSet rs = new ResourceSetImpl();
		rs.getResourceFactoryRegistry().getExtensionToFactoryMap().put("*", new XMIResourceFactoryImpl());
		return rs;
	}

	public static EPackage loadEcore(ResourceSet rs, String ecorePath) throws Exception {
		Resource r = rs.getResource(URI.createFileURI(new File(ecorePath).getAbsolutePath()), true);
		r.load(null);
		for (EObject o : r.getContents()) {
			if (o instanceof EPackage) {
				EPackage pkg = (EPackage) o;
				EPackage.Registry.INSTANCE.put(pkg.getNsURI(), pkg);
				rs.getPackageRegistry().put(pkg.getNsURI(), pkg);
				return pkg;
			}
		}
		throw new IllegalStateException("No EPackage found in " + ecorePath);
	}

	public static EObject newInstance(EPackage pkg, String className) {
		EClassifier c = pkg.getEClassifier(className);
		if (!(c instanceof EClass)) throw new IllegalArgumentException("Not an EClass: " + className);
		return pkg.getEFactoryInstance().create((EClass) c);
	}

	public static void set(EObject obj, String feature, Object value) {
		EStructuralFeature f = obj.eClass().getEStructuralFeature(feature);
		obj.eSet(f, value);
	}

	@SuppressWarnings("unchecked")
	public static void add(EObject obj, String feature, Object value) {
		EStructuralFeature f = obj.eClass().getEStructuralFeature(feature);
		((java.util.List<Object>) obj.eGet(f)).add(value);
	}

	public static Resource createInstanceResource(ResourceSet rs, String outPath) {
		return rs.createResource(URI.createFileURI(new File(outPath).getAbsolutePath()));
	}

	public static Resource loadInstance(ResourceSet rs, String inPath) throws Exception {
		Resource r = rs.getResource(URI.createFileURI(new File(inPath).getAbsolutePath()), true);
		r.load(null);
		return r;
	}

	public static void save(Resource r) throws Exception {
		Map<Object, Object> opts = new HashMap<>();
		opts.put(XMIResource.OPTION_SCHEMA_LOCATION, Boolean.TRUE);
		r.save(opts);
	}
}
