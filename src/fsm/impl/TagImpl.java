/**
 */
package fsm.impl;

import fsm.FsmPackage;
import fsm.State;
import fsm.Tag;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Tag</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fsm.impl.TagImpl#isDistinguished <em>Distinguished</em>}</li>
 *   <li>{@link fsm.impl.TagImpl#getFirstState <em>First State</em>}</li>
 *   <li>{@link fsm.impl.TagImpl#getSecondState <em>Second State</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TagImpl extends MinimalEObjectImpl.Container implements Tag {
	/**
	 * The default value of the '{@link #isDistinguished() <em>Distinguished</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isDistinguished()
	 * @generated
	 * @ordered
	 */
	protected static final boolean DISTINGUISHED_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isDistinguished() <em>Distinguished</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isDistinguished()
	 * @generated
	 * @ordered
	 */
	protected boolean distinguished = DISTINGUISHED_EDEFAULT;

	/**
	 * The cached value of the '{@link #getFirstState() <em>First State</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFirstState()
	 * @generated
	 * @ordered
	 */
	protected State firstState;

	/**
	 * The cached value of the '{@link #getSecondState() <em>Second State</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSecondState()
	 * @generated
	 * @ordered
	 */
	protected State secondState;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TagImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return FsmPackage.Literals.TAG;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isDistinguished() {
		return distinguished;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDistinguished(boolean newDistinguished) {
		boolean oldDistinguished = distinguished;
		distinguished = newDistinguished;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FsmPackage.TAG__DISTINGUISHED, oldDistinguished, distinguished));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public State getFirstState() {
		if (firstState != null && firstState.eIsProxy()) {
			InternalEObject oldFirstState = (InternalEObject)firstState;
			firstState = (State)eResolveProxy(oldFirstState);
			if (firstState != oldFirstState) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, FsmPackage.TAG__FIRST_STATE, oldFirstState, firstState));
			}
		}
		return firstState;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public State basicGetFirstState() {
		return firstState;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFirstState(State newFirstState) {
		State oldFirstState = firstState;
		firstState = newFirstState;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FsmPackage.TAG__FIRST_STATE, oldFirstState, firstState));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public State getSecondState() {
		if (secondState != null && secondState.eIsProxy()) {
			InternalEObject oldSecondState = (InternalEObject)secondState;
			secondState = (State)eResolveProxy(oldSecondState);
			if (secondState != oldSecondState) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, FsmPackage.TAG__SECOND_STATE, oldSecondState, secondState));
			}
		}
		return secondState;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public State basicGetSecondState() {
		return secondState;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSecondState(State newSecondState) {
		State oldSecondState = secondState;
		secondState = newSecondState;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FsmPackage.TAG__SECOND_STATE, oldSecondState, secondState));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case FsmPackage.TAG__DISTINGUISHED:
				return isDistinguished();
			case FsmPackage.TAG__FIRST_STATE:
				if (resolve) return getFirstState();
				return basicGetFirstState();
			case FsmPackage.TAG__SECOND_STATE:
				if (resolve) return getSecondState();
				return basicGetSecondState();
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
			case FsmPackage.TAG__DISTINGUISHED:
				setDistinguished((Boolean)newValue);
				return;
			case FsmPackage.TAG__FIRST_STATE:
				setFirstState((State)newValue);
				return;
			case FsmPackage.TAG__SECOND_STATE:
				setSecondState((State)newValue);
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
			case FsmPackage.TAG__DISTINGUISHED:
				setDistinguished(DISTINGUISHED_EDEFAULT);
				return;
			case FsmPackage.TAG__FIRST_STATE:
				setFirstState((State)null);
				return;
			case FsmPackage.TAG__SECOND_STATE:
				setSecondState((State)null);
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
			case FsmPackage.TAG__DISTINGUISHED:
				return distinguished != DISTINGUISHED_EDEFAULT;
			case FsmPackage.TAG__FIRST_STATE:
				return firstState != null;
			case FsmPackage.TAG__SECOND_STATE:
				return secondState != null;
		}
		return super.eIsSet(featureID);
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
		result.append(" (distinguished: ");
		result.append(distinguished);
		result.append(')');
		return result.toString();
	}

} //TagImpl
