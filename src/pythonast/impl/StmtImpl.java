/**
 */
package pythonast.impl;

import org.eclipse.emf.ecore.EClass;

import pythonast.PythonastPackage;
import pythonast.Stmt;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Stmt</b></em>'.
 * <!-- end-user-doc -->
 *
 * @generated
 */
public abstract class StmtImpl extends ASTImpl implements Stmt {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected StmtImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PythonastPackage.eINSTANCE.getStmt();
	}

} //StmtImpl
