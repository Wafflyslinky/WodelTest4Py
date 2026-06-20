/**
 */
package pythonast;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Slice</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Slice#getLower <em>Lower</em>}</li>
 *   <li>{@link pythonast.Slice#getUpper <em>Upper</em>}</li>
 *   <li>{@link pythonast.Slice#getStep <em>Step</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getSlice()
 * @model
 * @generated
 */
public interface Slice extends ExpressionBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Lower</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Lower</em>' containment reference.
	 * @see #setLower(ExpressionBase)
	 * @see pythonast.PythonastPackage#getSlice_Lower()
	 * @model containment="true"
	 * @generated
	 */
	ExpressionBase getLower();

	/**
	 * Sets the value of the '{@link pythonast.Slice#getLower <em>Lower</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Lower</em>' containment reference.
	 * @see #getLower()
	 * @generated
	 */
	void setLower(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Upper</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Upper</em>' containment reference.
	 * @see #setUpper(ExpressionBase)
	 * @see pythonast.PythonastPackage#getSlice_Upper()
	 * @model containment="true"
	 * @generated
	 */
	ExpressionBase getUpper();

	/**
	 * Sets the value of the '{@link pythonast.Slice#getUpper <em>Upper</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Upper</em>' containment reference.
	 * @see #getUpper()
	 * @generated
	 */
	void setUpper(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Step</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Step</em>' containment reference.
	 * @see #setStep(ExpressionBase)
	 * @see pythonast.PythonastPackage#getSlice_Step()
	 * @model containment="true"
	 * @generated
	 */
	ExpressionBase getStep();

	/**
	 * Sets the value of the '{@link pythonast.Slice#getStep <em>Step</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Step</em>' containment reference.
	 * @see #getStep()
	 * @generated
	 */
	void setStep(ExpressionBase value);

} // Slice
