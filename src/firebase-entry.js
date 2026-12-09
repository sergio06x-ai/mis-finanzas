// Empaqueta solo lo que la app usa de Firebase (se genera www/firebase.bundle.js)
export { initializeApp } from "firebase/app";
export { getAuth, onAuthStateChanged, signInWithEmailAndPassword, createUserWithEmailAndPassword, sendPasswordResetEmail, signOut, setPersistence, browserLocalPersistence, indexedDBLocalPersistence } from "firebase/auth";
export { initializeFirestore, persistentLocalCache, persistentMultipleTabManager, doc, collection, onSnapshot, setDoc, deleteDoc } from "firebase/firestore";
