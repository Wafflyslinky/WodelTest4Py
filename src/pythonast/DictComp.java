/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Dict Comp</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.DictComp#getKey <em>Key</em>}</li>
 *   <li>{@link pythonast.DictComp#getValue <em>Value</em>}</li>
 *   <li>{@link pythonast.DictComp#getGenerators <em>Generators</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getDictComp()
 * @model
 * @generated
 */
public interface DictComp extends ExpressionBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Key</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Key</em>' containment reference.
	 * @see #setKey(ExpressionBase)
	 * @see pythonast.PythonastPackage#getDictComp_Key()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getKey();

	/**
	 * Sets the value of the '{@link pythonast.DictComp#getKey <em>Key</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Key</em>' containment reference.
	 * @see #getKey()
	 * @generated
	 */
	void setKey(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' containment reference.
	 * @see #setValue(ExpressionBase)
	 * @see pythonast.PythonastPackage#getDictComp_Value()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getValue();

	/**
	 * Sets the value of the '{@link pythonast.DictComp#getValue <em>Value</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' containment reference.
	 * @see #getValue()
	 * @generated
	 */
	void setValue(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Generators</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Comprehension}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Generators</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getDictComp_Generators()
	 * @model containment="true"
	 * @generated
	 */
	EList<Comprehension> getGenerators();

} // DictComp
