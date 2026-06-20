/**
 */
package pythonast.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import pythonast.ExpressionBase;
import pythonast.NamedElement;
import pythonast.PythonastPackage;
import pythonast.WithItem;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>With Item</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link pythonast.impl.WithItemImpl#getName <em>Name</em>}</li>
 *   <li>{@link pythonast.impl.WithItemImpl#getContext_expr <em>Context expr</em>}</li>
 *   <li>{@link pythonast.impl.WithItemImpl#getOptional_vars <em>Optional vars</em>}</li>
 * </ul>
 *
 * @generated
 */
public class WithItemImpl extends ASTImpl implements WithItem {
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
	 * The cached value of the '{@link #getContext_expr() <em>Context expr</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getContext_expr()
	 * @generated
	 * @ordered
	 */
	protected ExpressionBase context_expr;

	/**
	 * The cached value of the '{@link #getOptional_vars() <em>Optional vars</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOptional_vars()
	 * @generated
	 * @ordered
	 */
	protected ExpressionBase optional_vars;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected WithItemImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PythonastPackage.eINSTANCE.getWithItem();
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
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.WITH_ITEM__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ExpressionBase getContext_expr() {
		return context_expr;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetContext_expr(ExpressionBase newContext_expr, NotificationChain msgs) {
		ExpressionBase oldContext_expr = context_expr;
		context_expr = newContext_expr;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, PythonastPackage.WITH_ITEM__CONTEXT_EXPR, oldContext_expr, newContext_expr);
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
	public void setContext_expr(ExpressionBase newContext_expr) {
		if (newContext_expr != context_expr) {
			NotificationChain msgs = null;
			if (context_expr != null)
				msgs = ((InternalEObject)context_expr).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.WITH_ITEM__CONTEXT_EXPR, null, msgs);
			if (newContext_expr != null)
				msgs = ((InternalEObject)newContext_expr).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.WITH_ITEM__CONTEXT_EXPR, null, msgs);
			msgs = basicSetContext_expr(newContext_expr, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.WITH_ITEM__CONTEXT_EXPR, newContext_expr, newContext_expr));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ExpressionBase getOptional_vars() {
		return optional_vars;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetOptional_vars(ExpressionBase newOptional_vars, NotificationChain msgs) {
		ExpressionBase oldOptional_vars = optional_vars;
		optional_vars = newOptional_vars;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, PythonastPackage.WITH_ITEM__OPTIONAL_VARS, oldOptional_vars, newOptional_vars);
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
	public void setOptional_vars(ExpressionBase newOptional_vars) {
		if (newOptional_vars != optional_vars) {
			NotificationChain msgs = null;
			if (optional_vars != null)
				msgs = ((InternalEObject)optional_vars).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.WITH_ITEM__OPTIONAL_VARS, null, msgs);
			if (newOptional_vars != null)
				msgs = ((InternalEObject)newOptional_vars).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.WITH_ITEM__OPTIONAL_VARS, null, msgs);
			msgs = basicSetOptional_vars(newOptional_vars, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.WITH_ITEM__OPTIONAL_VARS, newOptional_vars, newOptional_vars));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case PythonastPackage.WITH_ITEM__CONTEXT_EXPR:
				return basicSetContext_expr(null, msgs);
			case PythonastPackage.WITH_ITEM__OPTIONAL_VARS:
				return basicSetOptional_vars(null, msgs);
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
			case PythonastPackage.WITH_ITEM__NAME:
				return getName();
			case PythonastPackage.WITH_ITEM__CONTEXT_EXPR:
				return getContext_expr();
			case PythonastPackage.WITH_ITEM__OPTIONAL_VARS:
				return getOptional_vars();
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
			case PythonastPackage.WITH_ITEM__NAME:
				setName((String)newValue);
				return;
			case PythonastPackage.WITH_ITEM__CONTEXT_EXPR:
				setContext_expr((ExpressionBase)newValue);
				return;
			case PythonastPackage.WITH_ITEM__OPTIONAL_VARS:
				setOptional_vars((ExpressionBase)newValue);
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
			case PythonastPackage.WITH_ITEM__NAME:
				setName(NAME_EDEFAULT);
				return;
			case PythonastPackage.WITH_ITEM__CONTEXT_EXPR:
				setContext_expr((ExpressionBase)null);
				return;
			case PythonastPackage.WITH_ITEM__OPTIONAL_VARS:
				setOptional_vars((ExpressionBase)null);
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
			case PythonastPackage.WITH_ITEM__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case PythonastPackage.WITH_ITEM__CONTEXT_EXPR:
				return context_expr != null;
			case PythonastPackage.WITH_ITEM__OPTIONAL_VARS:
				return optional_vars != null;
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
				case PythonastPackage.WITH_ITEM__NAME: return PythonastPackage.NAMED_ELEMENT__NAME;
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
				case PythonastPackage.NAMED_ELEMENT__NAME: return PythonastPackage.WITH_ITEM__NAME;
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

} //WithItemImpl
