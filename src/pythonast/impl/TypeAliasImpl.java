/**
 */
package pythonast.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import pythonast.ExpressionBase;
import pythonast.NamedElement;
import pythonast.PythonastPackage;
import pythonast.TypeAlias;
import pythonast.TypeParamBase;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Type Alias</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link pythonast.impl.TypeAliasImpl#getName <em>Name</em>}</li>
 *   <li>{@link pythonast.impl.TypeAliasImpl#getNameExpr <em>Name Expr</em>}</li>
 *   <li>{@link pythonast.impl.TypeAliasImpl#getType_params <em>Type params</em>}</li>
 *   <li>{@link pythonast.impl.TypeAliasImpl#getValue <em>Value</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TypeAliasImpl extends StmtImpl implements TypeAlias {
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
	 * The cached value of the '{@link #getNameExpr() <em>Name Expr</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNameExpr()
	 * @generated
	 * @ordered
	 */
	protected ExpressionBase nameExpr;

	/**
	 * The cached value of the '{@link #getType_params() <em>Type params</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType_params()
	 * @generated
	 * @ordered
	 */
	protected EList<TypeParamBase> type_params;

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
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TypeAliasImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PythonastPackage.eINSTANCE.getTypeAlias();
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
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.TYPE_ALIAS__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ExpressionBase getNameExpr() {
		return nameExpr;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetNameExpr(ExpressionBase newNameExpr, NotificationChain msgs) {
		ExpressionBase oldNameExpr = nameExpr;
		nameExpr = newNameExpr;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, PythonastPackage.TYPE_ALIAS__NAME_EXPR, oldNameExpr, newNameExpr);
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
	public void setNameExpr(ExpressionBase newNameExpr) {
		if (newNameExpr != nameExpr) {
			NotificationChain msgs = null;
			if (nameExpr != null)
				msgs = ((InternalEObject)nameExpr).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.TYPE_ALIAS__NAME_EXPR, null, msgs);
			if (newNameExpr != null)
				msgs = ((InternalEObject)newNameExpr).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.TYPE_ALIAS__NAME_EXPR, null, msgs);
			msgs = basicSetNameExpr(newNameExpr, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.TYPE_ALIAS__NAME_EXPR, newNameExpr, newNameExpr));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<TypeParamBase> getType_params() {
		if (type_params == null) {
			type_params = new EObjectContainmentEList<TypeParamBase>(TypeParamBase.class, this, PythonastPackage.TYPE_ALIAS__TYPE_PARAMS);
		}
		return type_params;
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
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, PythonastPackage.TYPE_ALIAS__VALUE, oldValue, newValue);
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
				msgs = ((InternalEObject)value).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.TYPE_ALIAS__VALUE, null, msgs);
			if (newValue != null)
				msgs = ((InternalEObject)newValue).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.TYPE_ALIAS__VALUE, null, msgs);
			msgs = basicSetValue(newValue, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.TYPE_ALIAS__VALUE, newValue, newValue));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case PythonastPackage.TYPE_ALIAS__NAME_EXPR:
				return basicSetNameExpr(null, msgs);
			case PythonastPackage.TYPE_ALIAS__TYPE_PARAMS:
				return ((InternalEList<?>)getType_params()).basicRemove(otherEnd, msgs);
			case PythonastPackage.TYPE_ALIAS__VALUE:
				return basicSetValue(null, msgs);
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
			case PythonastPackage.TYPE_ALIAS__NAME:
				return getName();
			case PythonastPackage.TYPE_ALIAS__NAME_EXPR:
				return getNameExpr();
			case PythonastPackage.TYPE_ALIAS__TYPE_PARAMS:
				return getType_params();
			case PythonastPackage.TYPE_ALIAS__VALUE:
				return getValue();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case PythonastPackage.TYPE_ALIAS__NAME:
				setName((String)newValue);
				return;
			case PythonastPackage.TYPE_ALIAS__NAME_EXPR:
				setNameExpr((ExpressionBase)newValue);
				return;
			case PythonastPackage.TYPE_ALIAS__TYPE_PARAMS:
				getType_params().clear();
				getType_params().addAll((Collection<? extends TypeParamBase>)newValue);
				return;
			case PythonastPackage.TYPE_ALIAS__VALUE:
				setValue((ExpressionBase)newValue);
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
			case PythonastPackage.TYPE_ALIAS__NAME:
				setName(NAME_EDEFAULT);
				return;
			case PythonastPackage.TYPE_ALIAS__NAME_EXPR:
				setNameExpr((ExpressionBase)null);
				return;
			case PythonastPackage.TYPE_ALIAS__TYPE_PARAMS:
				getType_params().clear();
				return;
			case PythonastPackage.TYPE_ALIAS__VALUE:
				setValue((ExpressionBase)null);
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
			case PythonastPackage.TYPE_ALIAS__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case PythonastPackage.TYPE_ALIAS__NAME_EXPR:
				return nameExpr != null;
			case PythonastPackage.TYPE_ALIAS__TYPE_PARAMS:
				return type_params != null && !type_params.isEmpty();
			case PythonastPackage.TYPE_ALIAS__VALUE:
				return value != null;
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
				case PythonastPackage.TYPE_ALIAS__NAME: return PythonastPackage.NAMED_ELEMENT__NAME;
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
				case PythonastPackage.NAMED_ELEMENT__NAME: return PythonastPackage.TYPE_ALIAS__NAME;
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
		result.append(')');
		return result.toString();
	}

} //TypeAliasImpl
