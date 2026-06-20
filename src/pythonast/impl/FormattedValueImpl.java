/**
 */
package pythonast.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import pythonast.ExpressionBase;
import pythonast.FormattedValue;
import pythonast.NamedElement;
import pythonast.PythonastPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Formatted Value</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link pythonast.impl.FormattedValueImpl#getName <em>Name</em>}</li>
 *   <li>{@link pythonast.impl.FormattedValueImpl#getValue <em>Value</em>}</li>
 *   <li>{@link pythonast.impl.FormattedValueImpl#getConversion <em>Conversion</em>}</li>
 *   <li>{@link pythonast.impl.FormattedValueImpl#getFormat_spec <em>Format spec</em>}</li>
 * </ul>
 *
 * @generated
 */
public class FormattedValueImpl extends ExpressionBaseImpl implements FormattedValue {
	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * The cached value of the '{@link #getValue() <em>Value</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getValue()
	 * @generated
	 * @ordered
	 */
	protected ExpressionBase value;

	/**
	 * The default value of the '{@link #getConversion() <em>Conversion</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getConversion()
	 * @generated
	 * @ordered
	 */
	protected static final int CONVERSION_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getConversion() <em>Conversion</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getConversion()
	 * @generated
	 * @ordered
	 */
	protected int conversion = CONVERSION_EDEFAULT;

	/**
	 * The cached value of the '{@link #getFormat_spec() <em>Format spec</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFormat_spec()
	 * @generated
	 * @ordered
	 */
	protected ExpressionBase format_spec;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected FormattedValueImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PythonastPackage.eINSTANCE.getFormattedValue();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.FORMATTED_VALUE__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ExpressionBase getValue() {
		return value;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetValue(ExpressionBase newValue, NotificationChain msgs) {
		ExpressionBase oldValue = value;
		value = newValue;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, PythonastPackage.FORMATTED_VALUE__VALUE, oldValue, newValue);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setValue(ExpressionBase newValue) {
		if (newValue != value) {
			NotificationChain msgs = null;
			if (value != null)
				msgs = ((InternalEObject)value).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.FORMATTED_VALUE__VALUE, null, msgs);
			if (newValue != null)
				msgs = ((InternalEObject)newValue).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.FORMATTED_VALUE__VALUE, null, msgs);
			msgs = basicSetValue(newValue, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.FORMATTED_VALUE__VALUE, newValue, newValue));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getConversion() {
		return conversion;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setConversion(int newConversion) {
		int oldConversion = conversion;
		conversion = newConversion;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.FORMATTED_VALUE__CONVERSION, oldConversion, conversion));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ExpressionBase getFormat_spec() {
		return format_spec;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetFormat_spec(ExpressionBase newFormat_spec, NotificationChain msgs) {
		ExpressionBase oldFormat_spec = format_spec;
		format_spec = newFormat_spec;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, PythonastPackage.FORMATTED_VALUE__FORMAT_SPEC, oldFormat_spec, newFormat_spec);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFormat_spec(ExpressionBase newFormat_spec) {
		if (newFormat_spec != format_spec) {
			NotificationChain msgs = null;
			if (format_spec != null)
				msgs = ((InternalEObject)format_spec).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.FORMATTED_VALUE__FORMAT_SPEC, null, msgs);
			if (newFormat_spec != null)
				msgs = ((InternalEObject)newFormat_spec).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.FORMATTED_VALUE__FORMAT_SPEC, null, msgs);
			msgs = basicSetFormat_spec(newFormat_spec, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.FORMATTED_VALUE__FORMAT_SPEC, newFormat_spec, newFormat_spec));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case PythonastPackage.FORMATTED_VALUE__VALUE:
				return basicSetValue(null, msgs);
			case PythonastPackage.FORMATTED_VALUE__FORMAT_SPEC:
				return basicSetFormat_spec(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case PythonastPackage.FORMATTED_VALUE__NAME:
				return getName();
			case PythonastPackage.FORMATTED_VALUE__VALUE:
				return getValue();
			case PythonastPackage.FORMATTED_VALUE__CONVERSION:
				return getConversion();
			case PythonastPackage.FORMATTED_VALUE__FORMAT_SPEC:
				return getFormat_spec();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case PythonastPackage.FORMATTED_VALUE__NAME:
				setName((String)newValue);
				return;
			case PythonastPackage.FORMATTED_VALUE__VALUE:
				setValue((ExpressionBase)newValue);
				return;
			case PythonastPackage.FORMATTED_VALUE__CONVERSION:
				setConversion((Integer)newValue);
				return;
			case PythonastPackage.FORMATTED_VALUE__FORMAT_SPEC:
				setFormat_spec((ExpressionBase)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case PythonastPackage.FORMATTED_VALUE__NAME:
				setName(NAME_EDEFAULT);
				return;
			case PythonastPackage.FORMATTED_VALUE__VALUE:
				setValue((ExpressionBase)null);
				return;
			case PythonastPackage.FORMATTED_VALUE__CONVERSION:
				setConversion(CONVERSION_EDEFAULT);
				return;
			case PythonastPackage.FORMATTED_VALUE__FORMAT_SPEC:
				setFormat_spec((ExpressionBase)null);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case PythonastPackage.FORMATTED_VALUE__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case PythonastPackage.FORMATTED_VALUE__VALUE:
				return value != null;
			case PythonastPackage.FORMATTED_VALUE__CONVERSION:
				return conversion != CONVERSION_EDEFAULT;
			case PythonastPackage.FORMATTED_VALUE__FORMAT_SPEC:
				return format_spec != null;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eBaseStructuralFeatureID(int derivedFeatureID, Class<?> baseClass) {
		if (baseClass == NamedElement.class) {
			switch (derivedFeatureID) {
				case PythonastPackage.FORMATTED_VALUE__NAME: return PythonastPackage.NAMED_ELEMENT__NAME;
				default: return -1;
			}
		}
		return super.eBaseStructuralFeatureID(derivedFeatureID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eDerivedStructuralFeatureID(int baseFeatureID, Class<?> baseClass) {
		if (baseClass == NamedElement.class) {
			switch (baseFeatureID) {
				case PythonastPackage.NAMED_ELEMENT__NAME: return PythonastPackage.FORMATTED_VALUE__NAME;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (name: ");
		result.append(name);
		result.append(", conversion: ");
		result.append(conversion);
		result.append(')');
		return result.toString();
	}

} //FormattedValueImpl
