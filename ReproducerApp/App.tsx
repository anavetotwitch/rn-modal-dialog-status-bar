import React, { useState } from 'react';
import { Button, Modal, StatusBar, StyleSheet, Text, View } from 'react-native';

// The Activity window: a dark screen with light status bar icons.
function App() {
  return (
    <View style={[styles.fill, styles.dark]}>
      <StatusBar barStyle="light-content" />
      <Text style={styles.lightText}>Activity window: light status bar icons</Text>
    </View>
  );
}

// Rendered by MainActivity in a full-screen Dialog window with dark status bar icons.
export function DialogScreen() {
  const [visible, setVisible] = useState(false);
  return (
    <View style={[styles.fill, styles.light]}>
      <Text>Dialog window: dark status bar icons</Text>
      <Button title="Open Modal" onPress={() => setVisible(true)} />
      <Modal
        visible={visible}
        transparent
        onRequestClose={() => setVisible(false)}
      >
        <View style={styles.fill}>
          <Text>Expected: the status bar icons stay dark.</Text>
          <Button title="Close Modal" onPress={() => setVisible(false)} />
        </View>
      </Modal>
    </View>
  );
}

const styles = StyleSheet.create({
  fill: {
    flex: 1,
    justifyContent: 'center',
    alignItems: 'center',
    gap: 16,
  },
  dark: {
    backgroundColor: '#000000',
  },
  light: {
    backgroundColor: '#ffffff',
  },
  lightText: {
    color: '#ffffff',
  },
});

export default App;
