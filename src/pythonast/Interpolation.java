/**
 */
package pythonast;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Interpolation</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Interpolation#getValue <em>Value</em>}</li>
 *   <li>{@link pythonast.Interpolation#getStr <em>Str</em>}</li>
 *   <li>{@link pythonast.Interpolation#getConversion <em>Conversion</em>}</li>
 *   <li>{@link pythonast.Interpolation#getFormat_spec <em>Format spec</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getInterpolation()
 * @model
 * @generated
 */
public interface Interpolation extends ExpressionBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' containment reference.
	 * @see #setValue(ExpressionBase)
	 * @see pythonast.PythonastPackage#getInterpolation_Value()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getValue();

	/**
	 * Sets the value of the '{@link pythonast.Interpolation#getValue <em>Value</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' containment reference.
	 * @see #getValue()
	 * @generated
	 */
	void setValue(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Str</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Str</em>' attribute.
	 * @see #setStr(String)
	 * @see pythonast.PythonastPackage#getInterpolation_Str()
	 * @model required="true"
	 * @generated
	 */
	String getStr();

	/**
	 * Sets the value of the '{@link pythonast.Interpolation#getStr <em>Str</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Str</em>' attribute.
	 * @see #getStr()
	 * @generated
	 */
	void setStr(String value);

	/**
	 * Returns the value of the '<em><b>Conversion</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Conversion</em>' attribute.
	 * @see #setConversion(int)
	 * @see pythonast.PythonastPackage#getInterpolation_Conversion()
	 * @model required="true"
	 * @generated
	 */
	int getConversion();

	/**
	 * Sets the value of the '{@link pythonast.Interpolation#getConversion <em>Conversion</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Conversion</em>' attribute.
	 * @see #getConversion()
	 * @generated
	 */
	void setConversion(int value);

	/**
	 * Returns the value of the '<em><b>Format spec</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Format spec</em>' containment reference.
	 * @see #setFormat_spec(ExpressionBase)
	 * @see pythonast.PythonastPackage#getInterpolation_Format_spec()
	 * @model containment="true"
	 * @generated
	 */
	ExpressionBase getFormat_spec();

	/**
	 * Sets the value of the '{@link pythonast.Interpolation#getFormat_spec <em>Format spec</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Format spec</em>' containment reference.
	 * @see #getFormat_spec()
	 * @generated
	 */
	void setFormat_spec(ExpressionBase value);

} // Interpolation
