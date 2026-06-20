/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Set Comp</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.SetComp#getElt <em>Elt</em>}</li>
 *   <li>{@link pythonast.SetComp#getGenerators <em>Generators</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getSetComp()
 * @model
 * @generated
 */
public interface SetComp extends ExpressionBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Elt</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Elt</em>' containment reference.
	 * @see #setElt(ExpressionBase)
	 * @see pythonast.PythonastPackage#getSetComp_Elt()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getElt();

	/**
	 * Sets the value of the '{@link pythonast.SetComp#getElt <em>Elt</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Elt</em>' containment reference.
	 * @see #getElt()
	 * @generated
	 */
	void setElt(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Generators</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Comprehension}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Generators</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getSetComp_Generators()
	 * @model containment="true"
	 * @generated
	 */
	EList<Comprehension> getGenerators();

} // SetComp
