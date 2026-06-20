/**
 */
package pythonast;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Subscript</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Subscript#getValue <em>Value</em>}</li>
 *   <li>{@link pythonast.Subscript#getSlice <em>Slice</em>}</li>
 *   <li>{@link pythonast.Subscript#getCtx <em>Ctx</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getSubscript()
 * @model
 * @generated
 */
public interface Subscript extends ExpressionBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' containment reference.
	 * @see #setValue(ExpressionBase)
	 * @see pythonast.PythonastPackage#getSubscript_Value()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getValue();

	/**
	 * Sets the value of the '{@link pythonast.Subscript#getValue <em>Value</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' containment reference.
	 * @see #getValue()
	 * @generated
	 */
	void setValue(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Slice</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Slice</em>' containment reference.
	 * @see #setSlice(ExpressionBase)
	 * @see pythonast.PythonastPackage#getSubscript_Slice()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getSlice();

	/**
	 * Sets the value of the '{@link pythonast.Subscript#getSlice <em>Slice</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Slice</em>' containment reference.
	 * @see #getSlice()
	 * @generated
	 */
	void setSlice(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Ctx</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ctx</em>' containment reference.
	 * @see #setCtx(ExprContext)
	 * @see pythonast.PythonastPackage#getSubscript_Ctx()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExprContext getCtx();

	/**
	 * Sets the value of the '{@link pythonast.Subscript#getCtx <em>Ctx</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Ctx</em>' containment reference.
	 * @see #getCtx()
	 * @generated
	 */
	void setCtx(ExprContext value);

} // Subscript
