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

import pythonast.Arg;
import pythonast.Arguments;
import pythonast.ExpressionBase;
import pythonast.NamedElement;
import pythonast.PythonastPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Arguments</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link pythonast.impl.ArgumentsImpl#getName <em>Name</em>}</li>
 *   <li>{@link pythonast.impl.ArgumentsImpl#getPosonlyargs <em>Posonlyargs</em>}</li>
 *   <li>{@link pythonast.impl.ArgumentsImpl#getArgs <em>Args</em>}</li>
 *   <li>{@link pythonast.impl.ArgumentsImpl#getVararg <em>Vararg</em>}</li>
 *   <li>{@link pythonast.impl.ArgumentsImpl#getKwonlyargs <em>Kwonlyargs</em>}</li>
 *   <li>{@link pythonast.impl.ArgumentsImpl#getKw_defaults <em>Kw defaults</em>}</li>
 *   <li>{@link pythonast.impl.ArgumentsImpl#getKwarg <em>Kwarg</em>}</li>
 *   <li>{@link pythonast.impl.ArgumentsImpl#getDefaults <em>Defaults</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ArgumentsImpl extends ASTImpl implements Arguments {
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
	 * The cached value of the '{@link #getPosonlyargs() <em>Posonlyargs</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPosonlyargs()
	 * @generated
	 * @ordered
	 */
	protected EList<Arg> posonlyargs;

	/**
	 * The cached value of the '{@link #getArgs() <em>Args</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getArgs()
	 * @generated
	 * @ordered
	 */
	protected EList<Arg> args;

	/**
	 * The cached value of the '{@link #getVararg() <em>Vararg</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVararg()
	 * @generated
	 * @ordered
	 */
	protected Arg vararg;

	/**
	 * The cached value of the '{@link #getKwonlyargs() <em>Kwonlyargs</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getKwonlyargs()
	 * @generated
	 * @ordered
	 */
	protected EList<Arg> kwonlyargs;

	/**
	 * The cached value of the '{@link #getKw_defaults() <em>Kw defaults</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getKw_defaults()
	 * @generated
	 * @ordered
	 */
	protected EList<ExpressionBase> kw_defaults;

	/**
	 * The cached value of the '{@link #getKwarg() <em>Kwarg</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getKwarg()
	 * @generated
	 * @ordered
	 */
	protected Arg kwarg;

	/**
	 * The cached value of the '{@link #getDefaults() <em>Defaults</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDefaults()
	 * @generated
	 * @ordered
	 */
	protected EList<ExpressionBase> defaults;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ArgumentsImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PythonastPackage.eINSTANCE.getArguments();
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
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.ARGUMENTS__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Arg> getPosonlyargs() {
		if (posonlyargs == null) {
			posonlyargs = new EObjectContainmentEList<Arg>(Arg.class, this, PythonastPackage.ARGUMENTS__POSONLYARGS);
		}
		return posonlyargs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Arg> getArgs() {
		if (args == null) {
			args = new EObjectContainmentEList<Arg>(Arg.class, this, PythonastPackage.ARGUMENTS__ARGS);
		}
		return args;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Arg getVararg() {
		return vararg;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetVararg(Arg newVararg, NotificationChain msgs) {
		Arg oldVararg = vararg;
		vararg = newVararg;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, PythonastPackage.ARGUMENTS__VARARG, oldVararg, newVararg);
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
	public void setVararg(Arg newVararg) {
		if (newVararg != vararg) {
			NotificationChain msgs = null;
			if (vararg != null)
				msgs = ((InternalEObject)vararg).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.ARGUMENTS__VARARG, null, msgs);
			if (newVararg != null)
				msgs = ((InternalEObject)newVararg).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.ARGUMENTS__VARARG, null, msgs);
			msgs = basicSetVararg(newVararg, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.ARGUMENTS__VARARG, newVararg, newVararg));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Arg> getKwonlyargs() {
		if (kwonlyargs == null) {
			kwonlyargs = new EObjectContainmentEList<Arg>(Arg.class, this, PythonastPackage.ARGUMENTS__KWONLYARGS);
		}
		return kwonlyargs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ExpressionBase> getKw_defaults() {
		if (kw_defaults == null) {
			kw_defaults = new EObjectContainmentEList<ExpressionBase>(ExpressionBase.class, this, PythonastPackage.ARGUMENTS__KW_DEFAULTS);
		}
		return kw_defaults;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Arg getKwarg() {
		return kwarg;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetKwarg(Arg newKwarg, NotificationChain msgs) {
		Arg oldKwarg = kwarg;
		kwarg = newKwarg;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, PythonastPackage.ARGUMENTS__KWARG, oldKwarg, newKwarg);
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
	public void setKwarg(Arg newKwarg) {
		if (newKwarg != kwarg) {
			NotificationChain msgs = null;
			if (kwarg != null)
				msgs = ((InternalEObject)kwarg).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.ARGUMENTS__KWARG, null, msgs);
			if (newKwarg != null)
				msgs = ((InternalEObject)newKwarg).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - PythonastPackage.ARGUMENTS__KWARG, null, msgs);
			msgs = basicSetKwarg(newKwarg, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, PythonastPackage.ARGUMENTS__KWARG, newKwarg, newKwarg));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ExpressionBase> getDefaults() {
		if (defaults == null) {
			defaults = new EObjectContainmentEList<ExpressionBase>(ExpressionBase.class, this, PythonastPackage.ARGUMENTS__DEFAULTS);
		}
		return defaults;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case PythonastPackage.ARGUMENTS__POSONLYARGS:
				return ((InternalEList<?>)getPosonlyargs()).basicRemove(otherEnd, msgs);
			case PythonastPackage.ARGUMENTS__ARGS:
				return ((InternalEList<?>)getArgs()).basicRemove(otherEnd, msgs);
			case PythonastPackage.ARGUMENTS__VARARG:
				return basicSetVararg(null, msgs);
			case PythonastPackage.ARGUMENTS__KWONLYARGS:
				return ((InternalEList<?>)getKwonlyargs()).basicRemove(otherEnd, msgs);
			case PythonastPackage.ARGUMENTS__KW_DEFAULTS:
				return ((InternalEList<?>)getKw_defaults()).basicRemove(otherEnd, msgs);
			case PythonastPackage.ARGUMENTS__KWARG:
				return basicSetKwarg(null, msgs);
			case PythonastPackage.ARGUMENTS__DEFAULTS:
				return ((InternalEList<?>)getDefaults()).basicRemove(otherEnd, msgs);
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
			case PythonastPackage.ARGUMENTS__NAME:
				return getName();
			case PythonastPackage.ARGUMENTS__POSONLYARGS:
				return getPosonlyargs();
			case PythonastPackage.ARGUMENTS__ARGS:
				return getArgs();
			case PythonastPackage.ARGUMENTS__VARARG:
				return getVararg();
			case PythonastPackage.ARGUMENTS__KWONLYARGS:
				return getKwonlyargs();
			case PythonastPackage.ARGUMENTS__KW_DEFAULTS:
				return getKw_defaults();
			case PythonastPackage.ARGUMENTS__KWARG:
				return getKwarg();
			case PythonastPackage.ARGUMENTS__DEFAULTS:
				return getDefaults();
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
			case PythonastPackage.ARGUMENTS__NAME:
				setName((String)newValue);
				return;
			case PythonastPackage.ARGUMENTS__POSONLYARGS:
				getPosonlyargs().clear();
				getPosonlyargs().addAll((Collection<? extends Arg>)newValue);
				return;
			case PythonastPackage.ARGUMENTS__ARGS:
				getArgs().clear();
				getArgs().addAll((Collection<? extends Arg>)newValue);
				return;
			case PythonastPackage.ARGUMENTS__VARARG:
				setVararg((Arg)newValue);
				return;
			case PythonastPackage.ARGUMENTS__KWONLYARGS:
				getKwonlyargs().clear();
				getKwonlyargs().addAll((Collection<? extends Arg>)newValue);
				return;
			case PythonastPackage.ARGUMENTS__KW_DEFAULTS:
				getKw_defaults().clear();
				getKw_defaults().addAll((Collection<? extends ExpressionBase>)newValue);
				return;
			case PythonastPackage.ARGUMENTS__KWARG:
				setKwarg((Arg)newValue);
				return;
			case PythonastPackage.ARGUMENTS__DEFAULTS:
				getDefaults().clear();
				getDefaults().addAll((Collection<? extends ExpressionBase>)newValue);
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
			case PythonastPackage.ARGUMENTS__NAME:
				setName(NAME_EDEFAULT);
				return;
			case PythonastPackage.ARGUMENTS__POSONLYARGS:
				getPosonlyargs().clear();
				return;
			case PythonastPackage.ARGUMENTS__ARGS:
				getArgs().clear();
				return;
			case PythonastPackage.ARGUMENTS__VARARG:
				setVararg((Arg)null);
				return;
			case PythonastPackage.ARGUMENTS__KWONLYARGS:
				getKwonlyargs().clear();
				return;
			case PythonastPackage.ARGUMENTS__KW_DEFAULTS:
				getKw_defaults().clear();
				return;
			case PythonastPackage.ARGUMENTS__KWARG:
				setKwarg((Arg)null);
				return;
			case PythonastPackage.ARGUMENTS__DEFAULTS:
				getDefaults().clear();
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
			case PythonastPackage.ARGUMENTS__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case PythonastPackage.ARGUMENTS__POSONLYARGS:
				return posonlyargs != null && !posonlyargs.isEmpty();
			case PythonastPackage.ARGUMENTS__ARGS:
				return args != null && !args.isEmpty();
			case PythonastPackage.ARGUMENTS__VARARG:
				return vararg != null;
			case PythonastPackage.ARGUMENTS__KWONLYARGS:
				return kwonlyargs != null && !kwonlyargs.isEmpty();
			case PythonastPackage.ARGUMENTS__KW_DEFAULTS:
				return kw_defaults != null && !kw_defaults.isEmpty();
			case PythonastPackage.ARGUMENTS__KWARG:
				return kwarg != null;
			case PythonastPackage.ARGUMENTS__DEFAULTS:
				return defaults != null && !defaults.isEmpty();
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
				case PythonastPackage.ARGUMENTS__NAME: return PythonastPackage.NAMED_ELEMENT__NAME;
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
				case PythonastPackage.NAMED_ELEMENT__NAME: return PythonastPackage.ARGUMENTS__NAME;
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

} //ArgumentsImpl
