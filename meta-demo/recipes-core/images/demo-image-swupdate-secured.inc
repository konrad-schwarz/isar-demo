# This software is a part of isar demo.
# Copyright (c) Siemens AG, 2026
#
# SPDX-License-Identifier: MIT

require recipes-core/images/demo-image-swupdate.inc

# meta-demo/recipes-core/customization
IMAGE_INSTALL:remove = "customization"
IMAGE_INSTALL += "customization-secured"

# meta-demo/recipes-support/swupdate-wfx-secured
IMAGE_INSTALL += "swupdate-wfx-secured"
