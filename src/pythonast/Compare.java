/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Compare</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Compare#getLeft <em>Left</em>}</li>
 *   <li>{@link pythonast.Compare#getOps <em>Ops</em>}</li>
 *   <li>{@link pythonast.Compare#getComparators <em>Comparators</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getCompare()
 * @model
 * @generated
 */
public interface Compare extends ExpressionBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Left</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Left</em>' containment reference.
	 * @see #setLeft(ExpressionBase)
	 * @see pythonast.PythonastPackage#getCompare_Left()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getLeft();

	/**
	 * Sets the value of the '{@link pythonast.Compare#getLeft <em>Left</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Left</em>' containment reference.
	 * @see #getLeft()
	 * @generated
	 */
	void setLeft(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Ops</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.CmpOpKind}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ops</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getCompare_Ops()
	 * @model containment="true"
	 * @generated
	 */
	EList<CmpOpKind> getOps();

	/**
	 * Returns the value of the '<em><b>Comparators</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExpressionBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Comparators</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getCompare_Comparators()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExpressionBase> getComparators();

} // Compare
