# Changelog

## [0.7.1](https://github.com/spotify/confidence-sdk-java/compare/v0.7.0...v0.7.1) (2026-12-04)


### 🐛 Bug Fixes

* run PR title lint on pull_request event ([56d52af](https://github.com/spotify/confidence-sdk-java/commit/56d52afb41b5090133f04f658458d7f46f28646e))


### 🧹 Chore

* **main:** release 0.7.1-SNAPSHOT ([#320](https://github.com/spotify/confidence-sdk-java/issues/320)) ([ba00de2](https://github.com/spotify/confidence-sdk-java/commit/ba00de2bd7010d86d3c502c22f2e0d6345868710))


### 📚 Documentation

* add reference to local resolver provider ([#324](https://github.com/spotify/confidence-sdk-java/issues/324)) ([8acb795](https://github.com/spotify/confidence-sdk-java/commit/8acb7951c4f8692b33cffc1dd13986ca42e3d0e6))

## [0.7.0](https://github.com/spotify/confidence-sdk-java/compare/v0.6.4...v0.7.0) (2026-03-25)


### Features

* Local resolve uses new state url endpoint ([#306](https://github.com/spotify/confidence-sdk-java/issues/306)) ([8807e2a](https://github.com/spotify/confidence-sdk-java/commit/8807e2ae5b0bf3df72207d60b3443cbb3ffa5b75))
* Remove Java-based Local OpenFeature Provider ([#314](https://github.com/spotify/confidence-sdk-java/issues/314)) ([938c40a](https://github.com/spotify/confidence-sdk-java/commit/938c40ad2c24295b893e4aaf996b752a2fcf1246))
* split EvaluationTrace into reason + error_code ([#319](https://github.com/spotify/confidence-sdk-java/issues/319)) ([4bcdfc3](https://github.com/spotify/confidence-sdk-java/commit/4bcdfc394208a0983bff92002d75e34cce9c145f))


### Bug Fixes

* replace insteance on panic, add tests ([#315](https://github.com/spotify/confidence-sdk-java/issues/315)) ([bc67f93](https://github.com/spotify/confidence-sdk-java/commit/bc67f93c6a3acac03b4e625e13780ce5f771ce0c))


### Documentation

* add getting involved section to contribution guidelines ([#317](https://github.com/spotify/confidence-sdk-java/issues/317)) ([cf7b581](https://github.com/spotify/confidence-sdk-java/commit/cf7b5817c3222e976a36d8bc2ee8bf3dc646d1d1))

## [0.6.4](https://github.com/spotify/confidence-sdk-java/compare/v0.6.3...v0.6.4) (2025-10-13)


### Bug Fixes

* chunk down flag assigned to not hit the max grpc limit ([#310](https://github.com/spotify/confidence-sdk-java/issues/310)) ([e9e91c4](https://github.com/spotify/confidence-sdk-java/commit/e9e91c44194b202230d9d638c988a58c6ba68d2f))


### Documentation

* add docs about sticky resolve ([#295](https://github.com/spotify/confidence-sdk-java/issues/295)) ([4039dcc](https://github.com/spotify/confidence-sdk-java/commit/4039dccb7b6c1675eec3925b390e791962415b8b))

## [0.6.3](https://github.com/spotify/confidence-sdk-java/compare/v0.6.2...v0.6.3) (2025-10-12)


### Bug Fixes

* make flag wasm logger wait ([#307](https://github.com/spotify/confidence-sdk-java/issues/307)) ([aeca792](https://github.com/spotify/confidence-sdk-java/commit/aeca79243d88201188c313dbd66c5f7171dd3527))

## [0.6.2](https://github.com/spotify/confidence-sdk-java/compare/v0.6.1...v0.6.2) (2025-10-10)


### Bug Fixes

* parallel set state ([#301](https://github.com/spotify/confidence-sdk-java/issues/301)) ([0071949](https://github.com/spotify/confidence-sdk-java/commit/0071949500a84cbd904c22e501329d58ea43ecf7))

## [0.6.1](https://github.com/spotify/confidence-sdk-java/compare/v0.6.0...v0.6.1) (2025-10-09)


### Bug Fixes

* bump proto remove unused function ([#298](https://github.com/spotify/confidence-sdk-java/issues/298)) ([064c6d6](https://github.com/spotify/confidence-sdk-java/commit/064c6d6dcdcd1afab014f1205b3cc402aec3ab09))

## [0.6.0](https://github.com/spotify/confidence-sdk-java/compare/v0.5.2...v0.6.0) (2025-10-08)


### Features

* thread local local wasm resolver ([#291](https://github.com/spotify/confidence-sdk-java/issues/291)) ([e45cb14](https://github.com/spotify/confidence-sdk-java/commit/e45cb14c64b6d09df699fbec7a0b37f807367017))


### Bug Fixes

* remove logs for not supporting sticky assignments in fetching the state ([#293](https://github.com/spotify/confidence-sdk-java/issues/293)) ([c549718](https://github.com/spotify/confidence-sdk-java/commit/c5497186b628f25147067675ec34a472e642e6e8))

## [0.5.2](https://github.com/spotify/confidence-sdk-java/compare/v0.5.1...v0.5.2) (2025-10-06)


### Bug Fixes

* move flush out of wasm resolver api ([#288](https://github.com/spotify/confidence-sdk-java/issues/288)) ([eaceaef](https://github.com/spotify/confidence-sdk-java/commit/eaceaefec8d6d6da72e836d728af9b18155a5970))

## [0.5.1](https://github.com/spotify/confidence-sdk-java/compare/v0.5.0...v0.5.1) (2025-10-06)


### Bug Fixes

* fix handling materializations ([#286](https://github.com/spotify/confidence-sdk-java/issues/286)) ([2c7e02f](https://github.com/spotify/confidence-sdk-java/commit/2c7e02f8dca8a1ee609c1008cfa5d25f91e837da))


### Documentation

* readme version update ([#278](https://github.com/spotify/confidence-sdk-java/issues/278)) ([3941940](https://github.com/spotify/confidence-sdk-java/commit/3941940505f77aabe85e2ecc5ddff8d91fd4bd9e))

## [0.5.0](https://github.com/spotify/confidence-sdk-java/compare/v0.4.0...v0.5.0) (2025-10-03)


### Features

* update sticky proto ([#282](https://github.com/spotify/confidence-sdk-java/issues/282)) ([102b04e](https://github.com/spotify/confidence-sdk-java/commit/102b04e6586ee4c109e7e4e49e0f32ae9ee2b2df))

## [0.4.0](https://github.com/spotify/confidence-sdk-java/compare/v0.3.1...v0.4.0) (2025-10-02)


### Features

* Add resolve sticky assignments strategy api to the local resolve provider ([#277](https://github.com/spotify/confidence-sdk-java/issues/277)) ([50e4846](https://github.com/spotify/confidence-sdk-java/commit/50e48468b808ef0bfbd0151e0e3aec1c5e68b608))

## [0.3.1](https://github.com/spotify/confidence-sdk-java/compare/v0.3.0...v0.3.1) (2025-09-18)


### Features

* AccountStateProvider based constructor for WASM testing ([#270](https://github.com/spotify/confidence-sdk-java/issues/270)) ([df31e47](https://github.com/spotify/confidence-sdk-java/commit/df31e473a4b161e2af68d05c4f91a6e2dec5e457))

## [0.3.0](https://github.com/spotify/confidence-sdk-java/compare/v0.2.7...v0.3.0) (2025-09-17)


### Features

* AccountStateProvider for testing ([#265](https://github.com/spotify/confidence-sdk-java/issues/265)) ([beb21f5](https://github.com/spotify/confidence-sdk-java/commit/beb21f551cd8eca74926400d7b4477cd5060ea26))
* Bump release please ([#267](https://github.com/spotify/confidence-sdk-java/issues/267)) ([3974865](https://github.com/spotify/confidence-sdk-java/commit/3974865bf69c1daeb6a1f159c0f2ff164dbc3365))

## [0.2.8](https://github.com/spotify/confidence-sdk-java/compare/v0.2.7...v0.2.8) (2025-09-17)


### ✨ New Features

* AccountStateProvider for testing ([#265](https://github.com/spotify/confidence-sdk-java/issues/265)) ([beb21f5](https://github.com/spotify/confidence-sdk-java/commit/beb21f551cd8eca74926400d7b4477cd5060ea26))


### 🧹 Chore

* **main:** release 0.2.8-SNAPSHOT ([#264](https://github.com/spotify/confidence-sdk-java/issues/264)) ([aa2e6ec](https://github.com/spotify/confidence-sdk-java/commit/aa2e6eca2d5c28d0416c2a6ff11f1e5f9f10a7bf))

## [0.2.7](https://github.com/spotify/confidence-sdk-java/compare/v0.2.6...v0.2.7) (2025-09-16)


### 🧹 Chore

* **main:** release 0.2.7-SNAPSHOT ([#262](https://github.com/spotify/confidence-sdk-java/issues/262)) ([595f90c](https://github.com/spotify/confidence-sdk-java/commit/595f90caf5ca7f9628a78a197904f130d2b9f685))

## [0.2.6](https://github.com/spotify/confidence-sdk-java/compare/v0.2.5...v0.2.6) (2025-09-16)


### 🧹 Chore

* **main:** release 0.2.6-SNAPSHOT ([#259](https://github.com/spotify/confidence-sdk-java/issues/259)) ([99a7bd1](https://github.com/spotify/confidence-sdk-java/commit/99a7bd102368968d0a086af80851baed2259e657))

## [0.2.5](https://github.com/spotify/confidence-sdk-java/compare/v0.2.4...v0.2.5) (2025-09-12)


### ✨ New Features

* Exposure logging toggle and WASM default ([#256](https://github.com/spotify/confidence-sdk-java/issues/256)) ([a7b73d5](https://github.com/spotify/confidence-sdk-java/commit/a7b73d5636ecab2f5092a2bf99a37a355a366f4d))


### 🧹 Chore

* **main:** release 0.2.5-SNAPSHOT ([#254](https://github.com/spotify/confidence-sdk-java/issues/254)) ([ddd634a](https://github.com/spotify/confidence-sdk-java/commit/ddd634a9b8a23551bbeabb6d63baa2abdedb8b2d))

## [0.2.4](https://github.com/spotify/confidence-sdk-java/compare/v0.2.3...v0.2.4) (2025-09-08)


### ✨ New Features

* [Local-Native] Targeting Key integer type ([#252](https://github.com/spotify/confidence-sdk-java/issues/252)) ([fea8fc5](https://github.com/spotify/confidence-sdk-java/commit/fea8fc58aae9b660ce76deaaf8c9dd6f10b77163))
* Integer targeting key native local resolve ([fea8fc5](https://github.com/spotify/confidence-sdk-java/commit/fea8fc58aae9b660ce76deaaf8c9dd6f10b77163))


### 🧹 Chore

* **main:** release 0.2.4-SNAPSHOT ([#249](https://github.com/spotify/confidence-sdk-java/issues/249)) ([16e1979](https://github.com/spotify/confidence-sdk-java/commit/16e19794839d2f8162c655b042be6d2f1320058b))


### 📚 Documentation

* restructure to focus on Openfeature ([#251](https://github.com/spotify/confidence-sdk-java/issues/251)) ([313a06f](https://github.com/spotify/confidence-sdk-java/commit/313a06f43b4899ea6056762ffd7b643d0aa792e9))

## [0.2.3](https://github.com/spotify/confidence-sdk-java/compare/v0.2.2...v0.2.3) (2025-08-28)


### 🐛 Bug Fixes

* make the wasm resolve thread safe ([#244](https://github.com/spotify/confidence-sdk-java/issues/244)) ([21e911a](https://github.com/spotify/confidence-sdk-java/commit/21e911a2b517ff285977ea41bd759b59a99e80ab))
* remove duplicate classes ([#248](https://github.com/spotify/confidence-sdk-java/issues/248)) ([9a3ebae](https://github.com/spotify/confidence-sdk-java/commit/9a3ebae405108b56c173ed5f46453657e66224fb))
* Remove generated google types ([#247](https://github.com/spotify/confidence-sdk-java/issues/247)) ([d9f58cc](https://github.com/spotify/confidence-sdk-java/commit/d9f58ccd03e4672a5ed2aed79bdd2f3ff40ec1c9))
* set resolver state with an alternating modules ([#242](https://github.com/spotify/confidence-sdk-java/issues/242)) ([534e6ca](https://github.com/spotify/confidence-sdk-java/commit/534e6caeb73bd28031cadf3dc14dbdd47ccc9cbb))


### 🧹 Chore

* **main:** release 0.2.3-SNAPSHOT ([#241](https://github.com/spotify/confidence-sdk-java/issues/241)) ([b74ee8f](https://github.com/spotify/confidence-sdk-java/commit/b74ee8f0a344485b41cc75e0ebfe7b7aede47de7))

## [0.2.2](https://github.com/spotify/confidence-sdk-java/compare/v0.2.1...v0.2.2) (2025-08-08)


### 🐛 Bug Fixes

* fix time in wasm local resolve ([#239](https://github.com/spotify/confidence-sdk-java/issues/239)) ([a3ad71a](https://github.com/spotify/confidence-sdk-java/commit/a3ad71ae07ba2128bdc12877a2a9b2d8e350c22b))


### 🧹 Chore

* **main:** release 0.2.2-SNAPSHOT ([#238](https://github.com/spotify/confidence-sdk-java/issues/238)) ([c1e41c0](https://github.com/spotify/confidence-sdk-java/commit/c1e41c0cd00e6ef2a82d55cf2847b1df982aeaf9))

## [0.2.1](https://github.com/spotify/confidence-sdk-java/compare/v0.2.0...v0.2.1) (2025-08-08)


### 🐛 Bug Fixes

* add more log resolve/assign values for the wasm ([#237](https://github.com/spotify/confidence-sdk-java/issues/237)) ([c8dcbea](https://github.com/spotify/confidence-sdk-java/commit/c8dcbea220768937cbd8b7c1c63569a8640e8fa6))


### 🧹 Chore

* **main:** release 0.2.1-SNAPSHOT ([#235](https://github.com/spotify/confidence-sdk-java/issues/235)) ([7e5a198](https://github.com/spotify/confidence-sdk-java/commit/7e5a1983d7f4b8ab4731c55763faf69154dc288c))

## [0.2.0](https://github.com/spotify/confidence-sdk-java/compare/v0.1.16...v0.2.0) (2025-08-08)


### ⚠ BREAKING CHANGES

* add new constructor that takes builder to replace deprecated ones ([#227](https://github.com/spotify/confidence-sdk-java/issues/227))

### 🐛 Bug Fixes

* add new constructor that takes builder to replace deprecated ones ([#227](https://github.com/spotify/confidence-sdk-java/issues/227)) ([4bbdb17](https://github.com/spotify/confidence-sdk-java/commit/4bbdb17da0dc6b283ce650615383b45af1d4c643))
* fix null value for env ([#234](https://github.com/spotify/confidence-sdk-java/issues/234)) ([078de1a](https://github.com/spotify/confidence-sdk-java/commit/078de1a05b5da4db32687a193966132c4962034f))


### 🧹 Chore

* **main:** release 0.1.17-SNAPSHOT ([#232](https://github.com/spotify/confidence-sdk-java/issues/232)) ([c18eb04](https://github.com/spotify/confidence-sdk-java/commit/c18eb04045ebdf4656e6923e09020d4600aa0498))
* update sdk name in catalog-info ([#229](https://github.com/spotify/confidence-sdk-java/issues/229)) ([37789b2](https://github.com/spotify/confidence-sdk-java/commit/37789b2f3f3d7ef0acaffe1b369f6772cfe43694))


### 📚 Documentation

* move Contributing file ([#231](https://github.com/spotify/confidence-sdk-java/issues/231)) ([93e01aa](https://github.com/spotify/confidence-sdk-java/commit/93e01aab84efef47cdb543cdff2ee84419bac9a5))

## [0.1.16](https://github.com/spotify/confidence-sdk-java/compare/v0.1.15...v0.1.16) (2025-08-08)


### ✨ New Features

* Add wasm to local ([#228](https://github.com/spotify/confidence-sdk-java/issues/228)) ([dca04fb](https://github.com/spotify/confidence-sdk-java/commit/dca04fb0fdd8afc7e3109d9d034d334016ff9cd7))


### 🧹 Chore

* **main:** release 0.1.16-SNAPSHOT ([#225](https://github.com/spotify/confidence-sdk-java/issues/225)) ([62d9686](https://github.com/spotify/confidence-sdk-java/commit/62d96865e5e7127e6cb556006d3b1dc7a8bd9e97))

## [0.1.15](https://github.com/spotify/confidence-sdk-java/compare/v0.1.14...v0.1.15) (2025-07-24)


### 🐛 Bug Fixes

* add reason ([#224](https://github.com/spotify/confidence-sdk-java/issues/224)) ([20d1a68](https://github.com/spotify/confidence-sdk-java/commit/20d1a6877441cc1dfc034a0044ef63ef6da8551c))


### 🧹 Chore

* **main:** release 0.1.15-SNAPSHOT ([#221](https://github.com/spotify/confidence-sdk-java/issues/221)) ([ea1651a](https://github.com/spotify/confidence-sdk-java/commit/ea1651ae771b8da0793659f649bbff2a3680ed51))

## [0.1.14](https://github.com/spotify/confidence-sdk-java/compare/v0.1.13...v0.1.14) (2025-07-23)


### 🐛 Bug Fixes

* shade flag resolver write log resolve ([#219](https://github.com/spotify/confidence-sdk-java/issues/219)) ([93a6133](https://github.com/spotify/confidence-sdk-java/commit/93a61335f436fde41f9168cc892ace89d031ce80))


### 🧹 Chore

* **main:** release 0.1.14-SNAPSHOT ([#218](https://github.com/spotify/confidence-sdk-java/issues/218)) ([1d46cbb](https://github.com/spotify/confidence-sdk-java/commit/1d46cbb3880b77be3ca2f090815894382a81546a))

## [0.1.13](https://github.com/spotify/confidence-sdk-java/compare/v0.1.12...v0.1.13) (2025-07-23)


### 🐛 Bug Fixes

* **ci:** fix not fail on javadoc deploy ([#216](https://github.com/spotify/confidence-sdk-java/issues/216)) ([b0b53dd](https://github.com/spotify/confidence-sdk-java/commit/b0b53dd83085f582a3c25ca03976cd0f43af5521))


### 🧹 Chore

* **main:** release 0.1.13-SNAPSHOT ([#215](https://github.com/spotify/confidence-sdk-java/issues/215)) ([58613e6](https://github.com/spotify/confidence-sdk-java/commit/58613e6a48a0136c608c20b4b08dd9f75fe91dba))

## [0.1.12](https://github.com/spotify/confidence-sdk-java/compare/v0.1.11...v0.1.12) (2025-07-23)


### 🐛 Bug Fixes

* **ci:** use central ([#214](https://github.com/spotify/confidence-sdk-java/issues/214)) ([a7125b4](https://github.com/spotify/confidence-sdk-java/commit/a7125b47d28e50f7db82acdcb2457b4b92f29956))
* fix deployment issue with empty javadocs ([#212](https://github.com/spotify/confidence-sdk-java/issues/212)) ([de412e5](https://github.com/spotify/confidence-sdk-java/commit/de412e579cecc35ec2e8dba1a2f7a93ce361b59e))


### 🧹 Chore

* **main:** release 0.1.12-SNAPSHOT ([#211](https://github.com/spotify/confidence-sdk-java/issues/211)) ([019177b](https://github.com/spotify/confidence-sdk-java/commit/019177b5ed552a3c103273eb457c246ce24a05d6))

## [0.1.11](https://github.com/spotify/confidence-sdk-java/compare/v0.1.10...v0.1.11) (2025-07-23)


### 🐛 Bug Fixes

* change to central publishing ([#205](https://github.com/spotify/confidence-sdk-java/issues/205)) ([7f7670e](https://github.com/spotify/confidence-sdk-java/commit/7f7670e49fe887b5cda73a244dac14a6d7448b78))
* change types to shaded ([#209](https://github.com/spotify/confidence-sdk-java/issues/209)) ([7f891a9](https://github.com/spotify/confidence-sdk-java/commit/7f891a9d596e9f5f6df7aa12e7d3d49fdaf08155))
* **ci:** add release please version to the pr ([#203](https://github.com/spotify/confidence-sdk-java/issues/203)) ([fff1fe7](https://github.com/spotify/confidence-sdk-java/commit/fff1fe782eb5ed62cbf62895b1a0e66cc0d8da7f))
* experimental using of local resolve ([#210](https://github.com/spotify/confidence-sdk-java/issues/210)) ([613f128](https://github.com/spotify/confidence-sdk-java/commit/613f128d0a659d9c077cd8f97e0afb4832204c50))
* fix logger ([#208](https://github.com/spotify/confidence-sdk-java/issues/208)) ([ca0d68d](https://github.com/spotify/confidence-sdk-java/commit/ca0d68dac757df1fb501cb7f4158b8fc2434c1f5))
* Fix versions ([#204](https://github.com/spotify/confidence-sdk-java/issues/204)) ([88ab816](https://github.com/spotify/confidence-sdk-java/commit/88ab81647da4c49795fcdfd4adbbe96e8bea58ed))
* project name was missing ([#201](https://github.com/spotify/confidence-sdk-java/issues/201)) ([4e34910](https://github.com/spotify/confidence-sdk-java/commit/4e34910a6675107be1f6cbb1cec3e31c0f61264b))


### ✨ New Features

* OpenFeature provider - Local resolve ([#192](https://github.com/spotify/confidence-sdk-java/issues/192)) ([083e3fc](https://github.com/spotify/confidence-sdk-java/commit/083e3fc06ce58de2ffdeb071ea8d70bc5d6ff38f))


### 🧹 Chore

* **main:** release 0.1.11-SNAPSHOT ([#198](https://github.com/spotify/confidence-sdk-java/issues/198)) ([355e063](https://github.com/spotify/confidence-sdk-java/commit/355e0636388f18d82b2ee579b38df72091c4a695))


### 📚 Documentation

* Align CHANGELOG with recent deployments ([#199](https://github.com/spotify/confidence-sdk-java/issues/199)) ([9cfec47](https://github.com/spotify/confidence-sdk-java/commit/9cfec477926ea9d71bf019eebe9d004db6eb6a3b))

## [0.1.10](https://github.com/spotify/confidence-sdk-java/compare/v0.1.8...v0.1.10) (2025-07-08)


### ✨ New Features

* add an async flag evaluation api ([#185](https://github.com/spotify/confidence-sdk-java/issues/185)) ([25bce7b](https://github.com/spotify/confidence-sdk-java/commit/25bce7bb3e412d0c477577990ccc9b6fe2d26c5c))

## [0.1.8](https://github.com/spotify/confidence-sdk-java/compare/v0.1.7...v0.1.8) (2025-04-28)


### 🐛 Bug Fixes

* change how we log resolve tester hints ([#177](https://github.com/spotify/confidence-sdk-java/issues/177)) ([00a8a90](https://github.com/spotify/confidence-sdk-java/commit/00a8a9008802dc2fd435faa04b2f5fe199fefddb))


### 🧹 Chore

* **main:** release 0.1.8-SNAPSHOT ([#181](https://github.com/spotify/confidence-sdk-java/issues/181)) ([b1a6353](https://github.com/spotify/confidence-sdk-java/commit/b1a635372d3938865c571258d69693b8bce93eec))

## [0.1.7](https://github.com/spotify/confidence-sdk-java/compare/v0.1.6...v0.1.7) (2025-04-17)


### ✨ New Features

* allow configuring grpc deadline ([#178](https://github.com/spotify/confidence-sdk-java/issues/178)) ([4a7ce14](https://github.com/spotify/confidence-sdk-java/commit/4a7ce1485169100226bea6849dc6f459f007f6d5))
* allow setting deadline ([4a7ce14](https://github.com/spotify/confidence-sdk-java/commit/4a7ce1485169100226bea6849dc6f459f007f6d5))


### 🧹 Chore

* correct the app version ([#180](https://github.com/spotify/confidence-sdk-java/issues/180)) ([14cf469](https://github.com/spotify/confidence-sdk-java/commit/14cf46942d2b59b82136411956111e11094332d1))
* **main:** release 0.1.7-SNAPSHOT ([#175](https://github.com/spotify/confidence-sdk-java/issues/175)) ([f504f64](https://github.com/spotify/confidence-sdk-java/commit/f504f649ccc41b14b592059453cb679f7c50eb21))


### 🔄 Refactoring

* hard coded version string updated by release-please ([#162](https://github.com/spotify/confidence-sdk-java/issues/162)) ([33886c6](https://github.com/spotify/confidence-sdk-java/commit/33886c6afd2d9d18566dc8e026a3662d06a627bf))

## [0.1.6](https://github.com/spotify/confidence-sdk-java/compare/v0.1.5...v0.1.6) (2025-04-01)


### ✨ New Features

* have Confidence.java implement the FlagEvaluator interface ([#174](https://github.com/spotify/confidence-sdk-java/issues/174)) ([bdc150c](https://github.com/spotify/confidence-sdk-java/commit/bdc150c6b6b4e3700749390b792e73b1edeec0b3))


### 🧹 Chore

* **main:** release 0.1.6-SNAPSHOT ([#172](https://github.com/spotify/confidence-sdk-java/issues/172)) ([92396f2](https://github.com/spotify/confidence-sdk-java/commit/92396f2725e05b3beafd55458355a345c7e68e72))

## [0.1.5](https://github.com/spotify/confidence-sdk-java/compare/v0.1.4...v0.1.5) (2025-03-28)


### 🐛 Bug Fixes

* ConfidenceStub fixes ([#171](https://github.com/spotify/confidence-sdk-java/issues/171)) ([52e78aa](https://github.com/spotify/confidence-sdk-java/commit/52e78aa30ede11c0a8271f3f8332a8cd69208315))


### 🧹 Chore

* **main:** release 0.1.5-SNAPSHOT ([#168](https://github.com/spotify/confidence-sdk-java/issues/168)) ([93dafd4](https://github.com/spotify/confidence-sdk-java/commit/93dafd49f99d78c7a6cd335642f3c4a9987e775a))

## [0.1.4](https://github.com/spotify/confidence-sdk-java/compare/v0.1.3...v0.1.4) (2025-03-11)


### ✨ New Features

* add ConfidenceStub for testing ([#167](https://github.com/spotify/confidence-sdk-java/issues/167)) ([993f348](https://github.com/spotify/confidence-sdk-java/commit/993f348c425f1b6f9bc4953545288a58cd7cb051))


### 🧹 Chore

* **main:** release 0.1.4-SNAPSHOT ([#165](https://github.com/spotify/confidence-sdk-java/issues/165)) ([86c7589](https://github.com/spotify/confidence-sdk-java/commit/86c75896b1faea3dc96004202610239a62de0268))

## [0.1.3](https://github.com/spotify/confidence-sdk-java/compare/v0.1.2...v0.1.3) (2024-12-04)


### 🐛 Bug Fixes

* add platform to telemetry ([#160](https://github.com/spotify/confidence-sdk-java/issues/160)) ([b85663f](https://github.com/spotify/confidence-sdk-java/commit/b85663ffe23eb840fd666be08078edaa1c007e90))
* send version in telemetry ([#161](https://github.com/spotify/confidence-sdk-java/issues/161)) ([eeaa25b](https://github.com/spotify/confidence-sdk-java/commit/eeaa25bc417e9bd804c84dd69710d53354770c1d))


### ✨ New Features

* add telemetry on resolve latency ([#158](https://github.com/spotify/confidence-sdk-java/issues/158)) ([4c4cd76](https://github.com/spotify/confidence-sdk-java/commit/4c4cd764d7080ee1162fe4d84a5caa9f3ea4d3ca))
* Resolve Debug to redirect to UI tool  ([#163](https://github.com/spotify/confidence-sdk-java/issues/163)) ([6aeb5bc](https://github.com/spotify/confidence-sdk-java/commit/6aeb5bc8ef0f8612dfb6b246ac6fbd4e9fa4e2b9))


### 🧹 Chore

* **main:** release 0.1.3-SNAPSHOT ([#153](https://github.com/spotify/confidence-sdk-java/issues/153)) ([790b6ac](https://github.com/spotify/confidence-sdk-java/commit/790b6acb2c652dfb2bc9eb0aeaaad7dc224c79b2))


### 📚 Documentation

* Update README.md ([#155](https://github.com/spotify/confidence-sdk-java/issues/155)) ([f67e451](https://github.com/spotify/confidence-sdk-java/commit/f67e4517b07f652e9be7ceb04fc2201dc6be64fa))


### 🔄 Refactoring

* align on a single way to define isProvider ([#159](https://github.com/spotify/confidence-sdk-java/issues/159)) ([8a452c1](https://github.com/spotify/confidence-sdk-java/commit/8a452c153cb954ab364eadb9e7344c97d6521fa5))

## [0.1.2](https://github.com/spotify/confidence-sdk-java/compare/v0.1.1...v0.1.2) (2024-06-24)


### 🧹 Chore

* **main:** release 0.1.2-SNAPSHOT ([#151](https://github.com/spotify/confidence-sdk-java/issues/151)) ([88e55d6](https://github.com/spotify/confidence-sdk-java/commit/88e55d68e84aa57397b0e47ff48f55fdff615b02))

## [0.1.1](https://github.com/spotify/confidence-sdk-java/compare/v0.1.0...v0.1.1) (2024-06-24)


### 🐛 Bug Fixes

* ConfidenceValue Struct build is public ([#148](https://github.com/spotify/confidence-sdk-java/issues/148)) ([e409393](https://github.com/spotify/confidence-sdk-java/commit/e40939308bc9c46396ad34f478bb56603d5389bd))


### 🧹 Chore

* **main:** release 0.1.1-SNAPSHOT ([#145](https://github.com/spotify/confidence-sdk-java/issues/145)) ([fc51bc0](https://github.com/spotify/confidence-sdk-java/commit/fc51bc036274afcded56378a39829ed59d7ff827))

## [0.1.0](https://github.com/spotify/confidence-sdk-java/compare/v0.0.15...v0.1.0) (2024-06-07)


### ⚠ BREAKING CHANGES

* Re-packaging ([#143](https://github.com/spotify/confidence-sdk-java/issues/143))

### 🧹 Chore

* **main:** release 0.0.16-SNAPSHOT ([#141](https://github.com/spotify/confidence-sdk-java/issues/141)) ([051b2d6](https://github.com/spotify/confidence-sdk-java/commit/051b2d67848e24b7ae435be9c7dfe47c99e12c5a))


### 🔄 Refactoring

* Re-packaging ([#143](https://github.com/spotify/confidence-sdk-java/issues/143)) ([645e677](https://github.com/spotify/confidence-sdk-java/commit/645e677712f6d715fa845affebb1a857619d0cff))

## [0.0.15](https://github.com/spotify/confidence-sdk-java/compare/v0.0.14...v0.0.15) (2024-06-04)


### ✨ New Features

* Telemetry ID improvements ([#140](https://github.com/spotify/confidence-sdk-java/issues/140)) ([8d22dc7](https://github.com/spotify/confidence-sdk-java/commit/8d22dc7d5e2180b5f5486f65cce52286e6bec18f))


### 🧹 Chore

* **main:** release 0.0.15-SNAPSHOT ([#137](https://github.com/spotify/confidence-sdk-java/issues/137)) ([42cec7f](https://github.com/spotify/confidence-sdk-java/commit/42cec7f3f09e43c82dd368af231b2638058fadaf))

## [0.0.14](https://github.com/spotify/confidence-sdk-java/compare/v0.0.13...v0.0.14) (2024-06-03)


### 🐛 Bug Fixes

* add context field in the payload ([#135](https://github.com/spotify/confidence-sdk-java/issues/135)) ([7f09f3e](https://github.com/spotify/confidence-sdk-java/commit/7f09f3edad1ab65a5ceec43401f0d1d5dbc8aa27))
* not break after manual flush ([#136](https://github.com/spotify/confidence-sdk-java/issues/136)) ([58fcd84](https://github.com/spotify/confidence-sdk-java/commit/58fcd849c81ff773d2874ef1f5ec50769d58b00d))


### 🧹 Chore

* **main:** release 0.0.14-SNAPSHOT ([#132](https://github.com/spotify/confidence-sdk-java/issues/132)) ([87407c7](https://github.com/spotify/confidence-sdk-java/commit/87407c72111cba8f5322e5591df7b9fafb0df29d))


### 📚 Documentation

* designed for backend ([#134](https://github.com/spotify/confidence-sdk-java/issues/134)) ([e220139](https://github.com/spotify/confidence-sdk-java/commit/e220139b6ac48ad2adec103f7401d3485d4247a2))

## [0.0.13](https://github.com/spotify/confidence-sdk-java/compare/v0.0.12...v0.0.13) (2024-05-24)


### ✨ New Features

* Add flush functionality ([#130](https://github.com/spotify/confidence-sdk-java/issues/130)) ([0483702](https://github.com/spotify/confidence-sdk-java/commit/0483702f56665cbda84360095183d2e577b67c59))


### 🧹 Chore

* **main:** release 0.0.13-SNAPSHOT ([#129](https://github.com/spotify/confidence-sdk-java/issues/129)) ([a0ad7a5](https://github.com/spotify/confidence-sdk-java/commit/a0ad7a59efe1cb77aae84ee0cd458934e1920873))

## [0.0.12](https://github.com/spotify/confidence-openfeature-provider-java/compare/v0.0.11...v0.0.12) (2024-05-23)


### ✨ New Features

* Native getEvaluation APIs ([#124](https://github.com/spotify/confidence-openfeature-provider-java/issues/124)) ([4ffa37f](https://github.com/spotify/confidence-openfeature-provider-java/commit/4ffa37f0251038561ee33209464c030d190348e3))


### 🧹 Chore

* **main:** release 0.0.12-SNAPSHOT ([#121](https://github.com/spotify/confidence-openfeature-provider-java/issues/121)) ([9bc883c](https://github.com/spotify/confidence-openfeature-provider-java/commit/9bc883ceb904659f580f21afb87aea172fcd37ad))


### 🔄 Refactoring

* align api with other sdks ([#125](https://github.com/spotify/confidence-openfeature-provider-java/issues/125)) ([f29035b](https://github.com/spotify/confidence-openfeature-provider-java/commit/f29035b650d4a07c495ceba75bf86d9049579fa5))
* Rename repo and pointers to sdk-java ([#127](https://github.com/spotify/confidence-openfeature-provider-java/issues/127)) ([6c60de6](https://github.com/spotify/confidence-openfeature-provider-java/commit/6c60de60df356d8ff90cfe730e8771e8b63ca044))

## [0.0.11](https://github.com/spotify/confidence-openfeature-provider-java/compare/v0.0.10...v0.0.11) (2024-04-30)


### 🐛 Bug Fixes

* adding connection keepalive for eventsender channel ([#118](https://github.com/spotify/confidence-openfeature-provider-java/issues/118)) ([394e377](https://github.com/spotify/confidence-openfeature-provider-java/commit/394e377bbe3bebca35419e9fc3546b7930b29d52))
* drop the flushpolicies interface to keep it simple ([#113](https://github.com/spotify/confidence-openfeature-provider-java/issues/113)) ([ba04c2d](https://github.com/spotify/confidence-openfeature-provider-java/commit/ba04c2d9f8c87864206192caa90a8ac148584cae))
* event engine rewrite  ([#117](https://github.com/spotify/confidence-openfeature-provider-java/issues/117)) ([b14e7d3](https://github.com/spotify/confidence-openfeature-provider-java/commit/b14e7d3c13ca593827433690c628a879a47d02dd))
* Event errors dont trigger retries ([81cfcfd](https://github.com/spotify/confidence-openfeature-provider-java/commit/81cfcfd1b1b92de3c732e6aa18e50fd18ded36d0))
* eventsender engine uploads on a cadence ([#112](https://github.com/spotify/confidence-openfeature-provider-java/issues/112)) ([1c895d0](https://github.com/spotify/confidence-openfeature-provider-java/commit/1c895d0757205090b7967a4717d6cc4ccc968c72))
* remove some protos that can cause collisions ([#110](https://github.com/spotify/confidence-openfeature-provider-java/issues/110)) ([08878af](https://github.com/spotify/confidence-openfeature-provider-java/commit/08878af001813e36e24966d5e2e5bceb513eaba6))
* Response Errors don't trigger retries ([#108](https://github.com/spotify/confidence-openfeature-provider-java/issues/108)) ([81cfcfd](https://github.com/spotify/confidence-openfeature-provider-java/commit/81cfcfd1b1b92de3c732e6aa18e50fd18ded36d0))


### ✨ New Features

* add logging with slf4j ([#90](https://github.com/spotify/confidence-openfeature-provider-java/issues/90)) ([9d10bfd](https://github.com/spotify/confidence-openfeature-provider-java/commit/9d10bfd5fd077f7af518b80f86bfe0d4d2728c00))
* Telemetry for Events (SDK metadata) ([#109](https://github.com/spotify/confidence-openfeature-provider-java/issues/109)) ([3447e47](https://github.com/spotify/confidence-openfeature-provider-java/commit/3447e47f12cf10e31740d6a934c4e6579c7c274b))
* Total Confidence - functionality to send tracking events ([#88](https://github.com/spotify/confidence-openfeature-provider-java/issues/88)) ([4106c9f](https://github.com/spotify/confidence-openfeature-provider-java/commit/4106c9f57e161f6e575f053b1c64814b7020092c))


### 🧹 Chore

* **main:** release 0.0.11-SNAPSHOT ([#98](https://github.com/spotify/confidence-openfeature-provider-java/issues/98)) ([173c72e](https://github.com/spotify/confidence-openfeature-provider-java/commit/173c72e212b0df56edf17f540ca474f4618707c3))


### 🔄 Refactoring

* Add message container to payload ([#119](https://github.com/spotify/confidence-openfeature-provider-java/issues/119)) ([176dec1](https://github.com/spotify/confidence-openfeature-provider-java/commit/176dec1ba1c997a5a753b7ac701433b716e7f8b5))
* Remove message container ([#120](https://github.com/spotify/confidence-openfeature-provider-java/issues/120)) ([55e495b](https://github.com/spotify/confidence-openfeature-provider-java/commit/55e495b6b6974cfebaae7fed66422e1679746ba4))

## [0.0.10](https://github.com/spotify/confidence-openfeature-provider-java/compare/v0.0.9...v0.0.10) (2024-03-19)


### 🐛 Bug Fixes

* add support for mapping a OF Number to proto ([6efb1c8](https://github.com/spotify/confidence-openfeature-provider-java/commit/6efb1c82fa108965bca4e4e12eb389dd37195718))
* support for mapping a OF Number to proto ([#93](https://github.com/spotify/confidence-openfeature-provider-java/issues/93)) ([6efb1c8](https://github.com/spotify/confidence-openfeature-provider-java/commit/6efb1c82fa108965bca4e4e12eb389dd37195718))


### 🧹 Chore

* adjust contributors ([#74](https://github.com/spotify/confidence-openfeature-provider-java/issues/74)) ([de42245](https://github.com/spotify/confidence-openfeature-provider-java/commit/de42245992a2d35125b62e460dc5336c89532c83))
* **main:** release 0.0.10-SNAPSHOT ([#86](https://github.com/spotify/confidence-openfeature-provider-java/issues/86)) ([d53f953](https://github.com/spotify/confidence-openfeature-provider-java/commit/d53f9534b0aa86a00b10ce98c4d51f0f9ce6d0e2))


### 📚 Documentation

* add readme about depending on snapshots ([#84](https://github.com/spotify/confidence-openfeature-provider-java/issues/84)) ([ec2871f](https://github.com/spotify/confidence-openfeature-provider-java/commit/ec2871fb9f608d171898dad770e8aa8500e9b093))

## [0.0.9](https://github.com/spotify/confidence-openfeature-provider-java/compare/v0.0.8...v0.0.9) (2024-02-01)


### 🧹 Chore

* **main:** release 0.0.9-SNAPSHOT ([#81](https://github.com/spotify/confidence-openfeature-provider-java/issues/81)) ([d5b1be8](https://github.com/spotify/confidence-openfeature-provider-java/commit/d5b1be8c91401ffbf68ea29051939d801be0f58e))
* Put generated protos under a different name ([#85](https://github.com/spotify/confidence-openfeature-provider-java/issues/85)) ([2e487cb](https://github.com/spotify/confidence-openfeature-provider-java/commit/2e487cbb52a487f1c5485fcee475773b2ebe9e47))

## [0.0.8](https://github.com/spotify/confidence-openfeature-provider-java/compare/v0.0.7...v0.0.8) (2024-02-01)


### ✨ New Features

* Enable users to customize the host and port for local resolver ([#80](https://github.com/spotify/confidence-openfeature-provider-java/issues/80)) ([10d5c6a](https://github.com/spotify/confidence-openfeature-provider-java/commit/10d5c6a0150d2392c22b3fa00d80069219f18ca6))


### 🧹 Chore

* **main:** release 0.0.8-SNAPSHOT ([#78](https://github.com/spotify/confidence-openfeature-provider-java/issues/78)) ([19d2809](https://github.com/spotify/confidence-openfeature-provider-java/commit/19d28099f6d9abe3e22c741b52981882087413c0))

## [0.0.7](https://github.com/spotify/confidence-openfeature-provider-java/compare/v0.0.6...v0.0.7) (2024-01-31)


### 🐛 Bug Fixes

* remove enforcing the targeting key to be present ([#77](https://github.com/spotify/confidence-openfeature-provider-java/issues/77)) ([3a0a4ef](https://github.com/spotify/confidence-openfeature-provider-java/commit/3a0a4ef5d26a3996c1360b4ffdbb7bd0a8b91720))


### 🧹 Chore

* **main:** release 0.0.7-SNAPSHOT ([#75](https://github.com/spotify/confidence-openfeature-provider-java/issues/75)) ([d9d8f5c](https://github.com/spotify/confidence-openfeature-provider-java/commit/d9d8f5cf202f963490368395ae2dbac9036b2e13))

## [0.0.6](https://github.com/spotify/confidence-openfeature-provider-java/compare/v0.0.5...v0.0.6) (2024-01-30)


### 🐛 Bug Fixes

* Shade dependencies ([#73](https://github.com/spotify/confidence-openfeature-provider-java/issues/73)) ([158bfd0](https://github.com/spotify/confidence-openfeature-provider-java/commit/158bfd0e87215619077dfb1861e477f0d2913398))


### 🧹 Chore

* **main:** release 0.0.6-SNAPSHOT ([#71](https://github.com/spotify/confidence-openfeature-provider-java/issues/71)) ([e30bb9d](https://github.com/spotify/confidence-openfeature-provider-java/commit/e30bb9d13ad7d1f005f7e45338f1a2022542a2cf))

## [0.0.5](https://github.com/spotify/confidence-openfeature-provider-java/compare/v0.0.4...v0.0.5) (2024-01-11)


### 🐛 Bug Fixes

* implement the shutdown function ([#70](https://github.com/spotify/confidence-openfeature-provider-java/issues/70)) ([659605c](https://github.com/spotify/confidence-openfeature-provider-java/commit/659605c2b52743569b0170ac3f4f8b3e78d7a330))
* implement the shutdown function to shutdown the grpc channel ([659605c](https://github.com/spotify/confidence-openfeature-provider-java/commit/659605c2b52743569b0170ac3f4f8b3e78d7a330))


### 🧹 Chore

* **main:** release 0.0.5-SNAPSHOT ([#67](https://github.com/spotify/confidence-openfeature-provider-java/issues/67)) ([f0af5eb](https://github.com/spotify/confidence-openfeature-provider-java/commit/f0af5eb4883f4c22bacf330b85b580d858c55529))


### 📚 Documentation

* Add Confidence link to the README ([#69](https://github.com/spotify/confidence-openfeature-provider-java/issues/69)) ([65af2dc](https://github.com/spotify/confidence-openfeature-provider-java/commit/65af2dc5edf10717b1a41718d85d26d0ae921504))

## [0.0.4](https://github.com/spotify/confidence-openfeature-provider-java/compare/v0.0.3...v0.0.4) (2023-11-09)


### ✨ New Features

* Add SDK id and version to requests ([#66](https://github.com/spotify/confidence-openfeature-provider-java/issues/66)) ([eb97dc7](https://github.com/spotify/confidence-openfeature-provider-java/commit/eb97dc7bb69608feb099831a82bec37673c0adb6))


### 🧹 Chore

* **main:** release 0.0.4-SNAPSHOT ([#63](https://github.com/spotify/confidence-openfeature-provider-java/issues/63)) ([470494e](https://github.com/spotify/confidence-openfeature-provider-java/commit/470494e9266f3060b62ac0b914db486d61e005d9))


### 📚 Documentation

* Install instructions in README ([#65](https://github.com/spotify/confidence-openfeature-provider-java/issues/65)) ([77ecd7d](https://github.com/spotify/confidence-openfeature-provider-java/commit/77ecd7d466b626e4953a659e783c30f76caba945))

## [0.0.3](https://github.com/spotify/confidence-openfeature-provider-java/compare/v0.0.2...v0.0.3) (2023-10-09)


### 🧹 Chore

* **main:** release 0.0.3-SNAPSHOT ([#55](https://github.com/spotify/confidence-openfeature-provider-java/issues/55)) ([10d0b85](https://github.com/spotify/confidence-openfeature-provider-java/commit/10d0b8516945aa1ca8864fc672a3d30dc7336472))


### 📚 Documentation

* Release guidelines ([#57](https://github.com/spotify/confidence-openfeature-provider-java/issues/57)) ([579793a](https://github.com/spotify/confidence-openfeature-provider-java/commit/579793a214d0fce301d0aa6de7ff436b993498d5))

## [0.0.2](https://github.com/spotify/confidence-openfeature-provider-java/compare/v0.0.1...v0.0.2) (2023-09-29)


### 🐛 Bug Fixes

* attach sources to deployment ([#51](https://github.com/spotify/confidence-openfeature-provider-java/issues/51)) ([d8b07f3](https://github.com/spotify/confidence-openfeature-provider-java/commit/d8b07f3a79c58b1ec2df341c513a5579973a9267))
* Testing fixes and package renaming ([#45](https://github.com/spotify/confidence-openfeature-provider-java/issues/45)) ([f143c4a](https://github.com/spotify/confidence-openfeature-provider-java/commit/f143c4af59a1eb244ab5a8774ac37a40b28d1f47))


### 🧹 Chore

* **main:** release 0.0.2-SNAPSHOT ([#43](https://github.com/spotify/confidence-openfeature-provider-java/issues/43)) ([77be02a](https://github.com/spotify/confidence-openfeature-provider-java/commit/77be02a10f556defb6b1cba5d55b5e971c710123))


### 📚 Documentation

* Add metadata to pom ([#52](https://github.com/spotify/confidence-openfeature-provider-java/issues/52)) ([037ba8d](https://github.com/spotify/confidence-openfeature-provider-java/commit/037ba8dbf8beee5315be49d60d1ba502e4170f48))
* Build javadocs jar ([#53](https://github.com/spotify/confidence-openfeature-provider-java/issues/53)) ([ff92968](https://github.com/spotify/confidence-openfeature-provider-java/commit/ff929688851deed478b87251c69714f7b8427212))
* Note about signing on local dev ([#50](https://github.com/spotify/confidence-openfeature-provider-java/issues/50)) ([c48f962](https://github.com/spotify/confidence-openfeature-provider-java/commit/c48f962963ec4018b7776082c489a98e383a6b65))

## 0.0.1 (2023-09-28)


### 🧹 Chore

* release 0.0.1 ([#42](https://github.com/spotify/confidence-openfeature-provider-java/issues/42)) ([7bb48bd](https://github.com/spotify/confidence-openfeature-provider-java/commit/7bb48bdca487e36a099afb5aef5997341193c1ad))


### 📚 Documentation

* update bootstrap-sha ([#41](https://github.com/spotify/confidence-openfeature-provider-java/issues/41)) ([75533d6](https://github.com/spotify/confidence-openfeature-provider-java/commit/75533d6432a678ec76a3d06ddda1cacdd8e8c86f))

## Changelog
