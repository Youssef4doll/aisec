const express = require('express');
const { Eureka } = require('eureka-js-client');

// Port read from the environment so several instances can run side by side
const PORT = parseInt(process.env.PORT, 10) || 8083;
const HOST = process.env.HOST || 'localhost';
const EUREKA_HOST = process.env.EUREKA_HOST || 'localhost';
const EUREKA_PORT = parseInt(process.env.EUREKA_PORT, 10) || 8761;

const app = express();

app.get('/api/meetings/hello', (req, res) => {
  res.send(`Hello from Meeting (port ${PORT})`);
});

const eureka = new Eureka({
  instance: {
    app: 'MEETING',
    instanceId: `${HOST}:meeting:${PORT}`,
    hostName: HOST,
    ipAddr: '127.0.0.1',
    port: { $: PORT, '@enabled': true },
    vipAddress: 'meeting',
    statusPageUrl: `http://${HOST}:${PORT}/api/meetings/hello`,
    homePageUrl: `http://${HOST}:${PORT}/`,
    dataCenterInfo: {
      '@class': 'com.netflix.appinfo.InstanceInfo$DefaultDataCenterInfo',
      name: 'MyOwn',
    },
  },
  eureka: {
    host: EUREKA_HOST,
    port: EUREKA_PORT,
    servicePath: '/eureka/apps/',
  },
});

app.listen(PORT, () => {
  console.log(`Meeting listening on port ${PORT}`);
  eureka.start((err) => {
    if (err) console.error('Eureka registration failed', err);
    else console.log('Registered with Eureka as MEETING');
  });
});

// Deregister from Eureka on shutdown
const shutdown = () => eureka.stop(() => process.exit(0));
process.on('SIGINT', shutdown);
process.on('SIGTERM', shutdown);
